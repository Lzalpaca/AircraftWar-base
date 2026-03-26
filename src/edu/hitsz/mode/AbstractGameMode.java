package edu.hitsz.mode;

/**
 * 游戏难度抽象模板类 - 模板模式
 * 定义游戏难度的算法框架
 */
public abstract class AbstractGameMode {
	protected int enemyMaxNumber;
	protected int eliteEnemyPercent;
	protected boolean hasBoss;
	protected int bossScoreThreshold;
	protected int bossHp;
	protected int mobHp;
	protected int eliteHp;
	protected int superEliteHp;
	protected int cycleDuration;
	protected boolean increaseDifficulty;

	/**
	 * 模板方法 - 初始化游戏难度设置
	 * 定义算法框架，具体步骤由子类实现
	 */
	public final void initializeDifficulty() {
		setBasicParameters();
		setEnemyParameters();
		setBossParameters();
		setDifficultyIncrease();
		printDifficultyInfo();
	}

	// 抽象方法 - 由子类实现

	/**
	 * 设置基本参数
	 */
	protected abstract void setBasicParameters();

	/**
	 * 设置敌机参数
	 */
	protected abstract void setEnemyParameters();

	/**
	 * 设置Boss参数
	 */
	protected abstract void setBossParameters();

	/**
	 * 设置难度增长
	 */
	protected abstract void setDifficultyIncrease();

	/**
	 * 增加难度 - 随时间增长的难度
	 */
	public abstract void increaseDifficulty(int currentTime, int currentScore);

	/**
	 * 打印难度信息
	 */
	protected void printDifficultyInfo() {
		System.out.println("游戏难度: " + getDifficultyName());
	}

	/**
	 * 获取难度名称
	 */
	public abstract String getDifficultyName();

	// Getter方法

	public int getEnemyMaxNumber() {
		return enemyMaxNumber;
	}

	public int getEliteEnemyPercent() {
		return eliteEnemyPercent;
	}

	public boolean hasBoss() {
		return hasBoss;
	}

	public int getBossScoreThreshold() {
		return bossScoreThreshold;
	}

	public int getBossHp() {
		return bossHp;
	}

	public int getMobHp() {
		return mobHp;
	}

	public int getEliteHp() {
		return eliteHp;
	}

	public int getSuperEliteHp() {
		return superEliteHp;
	}

	public int getCycleDuration() {
		return cycleDuration;
	}

	public boolean isIncreaseDifficulty() {
		return increaseDifficulty;
	}
}