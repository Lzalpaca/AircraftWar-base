package edu.hitsz.application;

import edu.hitsz.aircraft.*;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.mode.AbstractGameMode;
import edu.hitsz.mode.EasyGameMode;
import edu.hitsz.mode.HardGameMode;
import edu.hitsz.mode.NormalGameMode;
import edu.hitsz.record.GameRecord;
import edu.hitsz.record.GameRecordDao;
import edu.hitsz.record.GameRecordDaolmpl;
import edu.hitsz.tool.*;
import edu.hitsz.frame.MainWindow;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.time.LocalDateTime;
import java.util.*;
import java.util.List;
import java.util.concurrent.*;


public class Game extends JPanel {

    private int backGroundTop = 0;

	private int difficulty; // 1:简单, 2:普通, 3:困难
	private boolean soundEnabled;
	private MusicThread bgmThread;          // 普通背景音乐
	private MusicThread bossBgmThread;
	private boolean gameRunning = true;
	private AbstractGameMode gameMode;
	private boolean bossMusicPlaying = false;


    private final ScheduledExecutorService executorService;


    private int timeInterval = 40;

    private final HeroAircraft heroAircraft;
    private final List<AbstractEnemyAircraft> enemyAircrafts;
    private final List<BaseBullet> heroBullets;
    private final List<BaseBullet> enemyBullets;
	private final List<AbstractTool> tools;
	private BombSubject bombSubject;
	private ScheduledFuture<?> recoverTask;

    private int enemyMaxNumber = 5;
	private int eliteEnemyPercent = 30;
	private boolean existBoss = false;
	private int bossAppearScore = 20;

    private int score = 0;

    private int time = 0;


    private int cycleDuration = 600;
    private int cycleTime = 0;


    private boolean gameOverFlag = false;

    public Game(int difficulty, boolean soundEnabled) {
		this.difficulty = difficulty;
		this.soundEnabled = soundEnabled;


		switch (difficulty) {
			case 1:
				gameMode = new EasyGameMode();
				break;
			case 2:
				gameMode = new NormalGameMode();
				break;
			case 3:
				gameMode = new HardGameMode();
				break;
			default:
				gameMode = new NormalGameMode();
		}

		gameMode.initializeDifficulty();

		this.enemyMaxNumber = gameMode.getEnemyMaxNumber();
		this.eliteEnemyPercent = gameMode.getEliteEnemyPercent();
		this.cycleDuration = gameMode.getCycleDuration();

		bombSubject = new BombSubject();

		heroAircraft = HeroAircraft.getInstance(
                Main.WINDOW_WIDTH / 2,
                Main.WINDOW_HEIGHT - ImageManager.HERO_IMAGE.getHeight() ,
                0, 0, 1000);

		heroAircraft.setGame(this);

        enemyAircrafts = new LinkedList<>();
        heroBullets = new LinkedList<>();
        enemyBullets = new LinkedList<>();
		tools = new LinkedList<>();

		if (soundEnabled) {
			startBackgroundMusic();
		}

        this.executorService = new ScheduledThreadPoolExecutor(1,
                new BasicThreadFactory.Builder().namingPattern("game-action-%d").daemon(true).build());

        new HeroController(this, heroAircraft);

    }

	private void startBackgroundMusic() {
		bgmThread = new MusicThread("src/videos/bgm.wav");
		bgmThread.start();
	}

	private void startBossBackgroundMusic() {
		if (soundEnabled && !bossMusicPlaying) {
			if (bgmThread != null && bgmThread.isPlaying()) {
				bgmThread.pauseMusic();
			}

			bossBgmThread = new MusicThread("src/videos/bgm_boss.wav", true); // 循环播放
			bossBgmThread.start();
			bossMusicPlaying = true;

			System.out.println("切换至Boss背景音乐");
		}
	}

	private void stopBossBackgroundMusic() {
		if (soundEnabled && bossMusicPlaying) {
			if (bossBgmThread != null) {
				bossBgmThread.stopMusic();
				bossBgmThread = null;
			}

			if (bgmThread != null) {
				bgmThread.resumeMusic();
			}

			bossMusicPlaying = false;
			System.out.println("切换回普通背景音乐");
		}
	}

	public void stopGame() {
		gameRunning = false;
		if (executorService != null && !executorService.isShutdown()) {
			executorService.shutdown();
		}
		if (bgmThread != null) {
			bgmThread.stopMusic();
		}
	}

	// 在Boss出现时调用此方法
	public void onBossAppear() {
		startBossBackgroundMusic();
		playBossAppearSound();
	}

	public void onBossDefeated() {
		stopBossBackgroundMusic();
	}

	private void ensureMusicState() {
		if (!existBoss && bossMusicPlaying) {
			stopBossBackgroundMusic();
		}

		if (existBoss && !bossMusicPlaying && soundEnabled) {
			startBossBackgroundMusic();
		}
	}

    public void action()
	{
        Runnable task = () ->
		{
            time += timeInterval;

			if (gameMode.isIncreaseDifficulty()) {
				gameMode.increaseDifficulty(time, score);
			}

            if (timeCountAndNewCycleJudge())
			{
                System.out.println(time);
				if (score > bossAppearScore && !existBoss) {
					EnemyAircraftFactory enemyAircraftFactory = new BossEnemyFactory();
					enemyAircrafts.add(enemyAircraftFactory.createEnemyAircraft(
									(int) (Main.WINDOW_WIDTH / 2),
									(int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
									2,
									2,
									100
							)
					);
					existBoss = true;
					bossAppearScore += 400;
					onBossAppear();
				}
				if (time % 12000 == 5400) {
					EnemyAircraftFactory enemyAircraftFactory = new SuperEliteEnemyFactory();
					enemyAircrafts.add(enemyAircraftFactory.createEnemyAircraft(
							(int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
							(int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
							0,
							6,
							100
							)
					);
				}
                if (enemyAircrafts.size() < enemyMaxNumber)
				{
                    EnemyAircraftFactory enemyAircraftFactory;
					if (Math.random() * 100 > eliteEnemyPercent)
					{
						enemyAircraftFactory = new MobEnemyFactory();
						enemyAircrafts.add(enemyAircraftFactory.createEnemyAircraft(
								(int) (Math.random() * (Main.WINDOW_WIDTH - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
								(int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
								0,
								6,
								30
								)
						);
					}
					else
					{
						enemyAircraftFactory = new EliteEnemyFactory();
						enemyAircrafts.add(enemyAircraftFactory.createEnemyAircraft(
								(int) (Math.random() * (Main.WINDOW_HEIGHT - ImageManager.MOB_ENEMY_IMAGE.getWidth())),
								(int) (Math.random() * Main.WINDOW_HEIGHT * 0.05),
								(Math.random() < 0.5 ? 1 : -1) * 2,
								6,
								60
								)
						);
					}
                }
                shootAction();
            }

			ensureMusicState();

            bulletsMoveAction();

            aircraftsMoveAction();

			toolsMoveAction();

            crashCheckAction();

            postProcessAction();

            repaint();

			if (heroAircraft.getHp() <= 0 && !gameOverFlag) {
				gameOverFlag = true;
				executorService.shutdown();
				handleGameOver();
			}
        };

        executorService.scheduleWithFixedDelay(task, timeInterval, timeInterval, TimeUnit.MILLISECONDS);
    }

	public void triggerBombEffect() {

		bombSubject.clearObservers();
		for (AbstractEnemyAircraft enemy : enemyAircrafts) {
			bombSubject.addObserver((BombObserver) enemy);
		}
		for (BaseBullet bullet : enemyBullets) {
			if (bullet instanceof EnemyBullet) {
				bombSubject.addObserver((BombObserver) bullet);
			}
		}

		bombSubject.notifyAllObservers();

		int bombScore = calculateBombScore();
		score += bombScore;

		playBombSound();
	}

	/**
	 * 计算炸弹清除的分数
	 */
	private int calculateBombScore() {
		int totalScore = 0;
		for (AbstractEnemyAircraft enemy : enemyAircrafts) {
			if (enemy.notValid()) {
				if (enemy instanceof MobEnemy) {
					totalScore += 10;
				} else if (enemy instanceof EliteEnemy) {
					totalScore += 20;
				} else if (enemy instanceof SuperEliteEnemy && enemy.getHp() <= 0) {
					totalScore += 30;
				}
			}
		}
		return totalScore;
	}

	private AbstractEnemyAircraft createEnemyAircraft(EnemyAircraftFactory factory, int x, int y, int speedX, int speedY, String type) {
		int hp = 0;
		switch (type) {
			case "Mob":
				hp = gameMode.getMobHp();
				break;
			case "Elite":
				hp = gameMode.getEliteHp();
				break;
			case "SuperElite":
				hp = gameMode.getSuperEliteHp();
				break;
		}
		return factory.createEnemyAircraft(x, y, speedX, speedY, hp);
	}

	public Game getGame() {
		return this;
	}

	private void handleGameOver() {
		gameOverFlag = true;

		if (bgmThread != null) {
			bgmThread.stopMusic();
		}
		if (bossBgmThread != null) {
			bossBgmThread.stopMusic();
		}

		if (soundEnabled) {
			new MusicThread("src/videos/game_over.wav").start();
		}

		SwingUtilities.invokeLater(() -> {
			String name = JOptionPane.showInputDialog(
					this,
					"游戏结束！您的分数: " + score + "\n请输入您的名字:",
					"游戏结束",
					JOptionPane.QUESTION_MESSAGE
			);

			if (name == null || name.trim().isEmpty()) {
				name = "匿名玩家";
			}

			saveGameRecord(name.trim(), score);

			showRankingDialogAndReturn();
		});
	}

	private void saveGameRecord(String playerName, int score) {
		try {
			GameRecord record = new GameRecord(playerName, score, LocalDateTime.now(), difficulty);
			GameRecordDao dao = new GameRecordDaolmpl(record);
			System.out.println("游戏记录保存成功");
		} catch (Exception e) {
			System.err.println("保存游戏记录失败: " + e.getMessage());
			e.printStackTrace();
		}
	}

	private void showRankingDialogAndReturn() {
		if (getTopLevelAncestor() instanceof MainWindow) {
			((MainWindow) getTopLevelAncestor()).showRanking(difficulty);
		}

		if (getTopLevelAncestor() instanceof MainWindow) {
			SwingUtilities.invokeLater(() -> {
				((MainWindow) getTopLevelAncestor()).returnToMainMenu();
			});
		}
	}

	public void playSoundEffect(String soundFile) {
		if (soundEnabled) {
			new MusicThread(soundFile).start();
		}
	}

    private boolean timeCountAndNewCycleJudge() {
        cycleTime += timeInterval;
        if (cycleTime >= cycleDuration) {
            cycleTime %= cycleDuration;
            return true;
        } else {
            return false;
        }
    }

    private void shootAction() {
		if (!enemyAircrafts.isEmpty())
		{
			for (AbstractEnemyAircraft enemy :enemyAircrafts)
			{
				enemyBullets.addAll(enemy.shoot());
			}
		}
        heroBullets.addAll(heroAircraft.shoot());
		playBulletSound();
    }

    private void bulletsMoveAction() {
        for (BaseBullet bullet : heroBullets) {
            bullet.forward();
        }
        for (BaseBullet bullet : enemyBullets) {
            bullet.forward();
        }
    }

    private void aircraftsMoveAction() {
        for (AbstractEnemyAircraft enemyAircraft : enemyAircrafts) {
            enemyAircraft.forward();
        }
    }

	private void toolsMoveAction()
	{
		for (AbstractTool tool : tools) {
			tool.forward();
		}
	}

    private void crashCheckAction() {
		for (BaseBullet bullet : enemyBullets)
		{
			if (bullet.notValid())
			{
				continue;
			}
			if (heroAircraft.crash(bullet))
			{
				heroAircraft.decreaseHp(bullet.getPower());
				bullet.vanish();
			}
		}

        for (BaseBullet bullet : heroBullets) {
            if (bullet.notValid())
			{
                continue;
            }
            for (AbstractEnemyAircraft enemyAircraft : enemyAircrafts)
			{
                if (enemyAircraft.notValid()) {
                    continue;
                }
                if (enemyAircraft.crash(bullet)) {
                    enemyAircraft.decreaseHp(bullet.getPower());
					playBulletHitSound();
                    bullet.vanish();
                    if (enemyAircraft.notValid())
					{
						if (enemyAircraft instanceof BossEnemy) {
							existBoss = false;
							onBossDefeated();
						}
						AbstractTool tool = enemyAircraft.dropTool();
						if (tool!=null) {
							tools.add(tool);
						}
						score += 10;
                    }
                }
                if (enemyAircraft.crash(heroAircraft) || heroAircraft.crash(enemyAircraft)) {
                    enemyAircraft.vanish();
                    heroAircraft.decreaseHp(Integer.MAX_VALUE);
                }
            }
        }

		for (AbstractTool tool : tools)
		{
			if (tool.notValid())
			{
				continue;
			}
			if (heroAircraft.crash(tool))
			{
				tool.supply(heroAircraft);
				tool.vanish();
				playPropSound();

				if (tool instanceof PropBullet || tool instanceof PropBulletPlus) {
					scheduleRecoverDefaultShoot();
				}
			}
		}
    }

	private void scheduleRecoverDefaultShoot() {
		if (recoverTask != null) {
			recoverTask.cancel(false);
		}

		recoverTask = executorService.schedule(() -> {
			heroAircraft.recoverDefaultShoot();
		}, 5000, TimeUnit.MILLISECONDS); // 5000毫秒 = 5秒
	}

    private void postProcessAction() {
        enemyBullets.removeIf(AbstractFlyingObject::notValid);
        heroBullets.removeIf(AbstractFlyingObject::notValid);
        enemyAircrafts.removeIf(AbstractFlyingObject::notValid);
		tools.removeIf(AbstractFlyingObject::notValid);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // 绘制背景,图片滚动
		switch (difficulty)
		{
			case 1:
				g.drawImage(ImageManager.BACKGROUND_IMAGE_EASY, 0, this.backGroundTop - Main.WINDOW_HEIGHT, null);
				g.drawImage(ImageManager.BACKGROUND_IMAGE_EASY, 0, this.backGroundTop, null);
				break;
			case 2:
				g.drawImage(ImageManager.BACKGROUND_IMAGE_NORMAL, 0, this.backGroundTop - Main.WINDOW_HEIGHT, null);
				g.drawImage(ImageManager.BACKGROUND_IMAGE_NORMAL, 0, this.backGroundTop, null);
				break;
			case 3:
				g.drawImage(ImageManager.BACKGROUND_IMAGE_HARD, 0, this.backGroundTop - Main.WINDOW_HEIGHT, null);
				g.drawImage(ImageManager.BACKGROUND_IMAGE_HARD, 0, this.backGroundTop, null);
				break;
			default:
				break;
		}

        this.backGroundTop += 1;
        if (this.backGroundTop == Main.WINDOW_HEIGHT) {
            this.backGroundTop = 0;
        }

        // 先绘制子弹，后绘制飞机
        // 这样子弹显示在飞机的下层
		paintImageWithPositionRevised(g, enemyBullets);
		paintImageWithPositionRevised(g, heroBullets);
		paintImageWithPositionRevised(g, tools);


        paintImageWithPositionRevised(g, enemyAircrafts);

        g.drawImage(ImageManager.HERO_IMAGE, heroAircraft.getLocationX() - ImageManager.HERO_IMAGE.getWidth() / 2,
                heroAircraft.getLocationY() - ImageManager.HERO_IMAGE.getHeight() / 2, null);

        //绘制得分和生命值
        paintScoreAndLife(g);

    }

    private void paintImageWithPositionRevised(Graphics g, List<? extends AbstractFlyingObject> objects) {
        if (objects.size() == 0) {
            return;
        }

        for (AbstractFlyingObject object : objects) {
            BufferedImage image = object.getImage();
            assert image != null : objects.getClass().getName() + " has no image! ";
            g.drawImage(image, object.getLocationX() - image.getWidth() / 2,
                    object.getLocationY() - image.getHeight() / 2, null);
        }
    }

    private void paintScoreAndLife(Graphics g) {
        int x = 10;
        int y = 25;
        g.setColor(new Color(16711680));
        g.setFont(new Font("SansSerif", Font.BOLD, 22));
        g.drawString("SCORE:" + this.score, x, y);
        y = y + 20;
        g.drawString("LIFE:" + this.heroAircraft.getHp(), x, y);
    }

	// 在子弹击中敌机时
	private void playBulletHitSound() {
		playSoundEffect("src/videos/bullet_hit.wav");
	}

	private void playBulletSound() {
		playSoundEffect("src/videos/bullet.wav");
	}

	// 在炸弹爆炸时
	private void playBombSound() {
		playSoundEffect("src/videos/bomb_explosion.wav");
	}

	// 在道具生效时
	private void playPropSound() {
		playSoundEffect("src/videos/get_supply.wav");
	}

	// 在Boss出场时
	private void playBossAppearSound() {
		playSoundEffect("src/videos/bgm_boss.wav");
	}

}
