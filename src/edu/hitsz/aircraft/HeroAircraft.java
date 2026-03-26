package edu.hitsz.aircraft;

import edu.hitsz.application.Game;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.bullet.ShootStrategy;
import edu.hitsz.bullet.StraightShoot;

import java.util.LinkedList;
import java.util.List;

/**
 * 英雄飞机，游戏玩家操控
 * @author hitsz
 */
public class HeroAircraft extends AbstractAircraft {
	private ShootStrategy defaultShootStrategy = new StraightShoot();
	private int defaultShootNum = 1;
	public static HeroAircraft instance = null;
	private Game game;

	public static synchronized HeroAircraft getInstance(int locationX, int locationY, int speedX, int speedY, int hp) {
		if (instance == null) {
			instance = new HeroAircraft(locationX, locationY, speedX, speedY, hp);
		}
		return instance;
	}

    private HeroAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY, hp);
		this.shootNum = 1;
		this.power = 30;
		this.direction = -1;
    }

    @Override
    public void forward() {
        // 英雄机由鼠标控制，不通过forward函数移动
    }

	public void setShootNum(int shootNum) {
		this.shootNum = shootNum;
	}

	public void recoverDefaultShoot() {
		this.setShootNum(defaultShootNum);
		this.setShootStrategy(defaultShootStrategy);
	}

	// 获取默认射击策略
	public ShootStrategy getDefaultShootStrategy() {
		return defaultShootStrategy;
	}

	public int getDefaultShootNum() {
		return defaultShootNum;
	}

	// 设置游戏实例
	public void setGame(Game game) {
		this.game = game;
	}

	// 获取游戏实例
	public Game getGame() {
		return game;
	}

	/*
    @Override
    public List<BaseBullet> shoot() {
        List<BaseBullet> res = new LinkedList<>();
        int x = this.getLocationX();
        int y = this.getLocationY() + direction*2;
        int speedX = 0;
        int speedY = this.getSpeedY() + direction*5;
        BaseBullet bullet;
        for(int i=0; i<shootNum; i++) {
            // 子弹发射位置相对飞机位置向前偏移
            // 多个子弹横向分散
            bullet = new HeroBullet(x + (i*2 - shootNum + 1)*10, y, speedX, speedY, power);
            res.add(bullet);
        }
        return res;
    }
	*/
}
