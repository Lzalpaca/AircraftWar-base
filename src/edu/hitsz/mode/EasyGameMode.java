package edu.hitsz.mode;

/**
 * 简单难度 - 模板模式的具体实现
 */
public class EasyGameMode extends AbstractGameMode {

	@Override
	protected void setBasicParameters() {
		enemyMaxNumber = 3;
		eliteEnemyPercent = 20;
		cycleDuration = 800;
	}

	@Override
	protected void setEnemyParameters() {
		mobHp = 20;
		eliteHp = 40;
		superEliteHp = 60;
	}

	@Override
	protected void setBossParameters() {
		hasBoss = false;
		bossScoreThreshold = Integer.MAX_VALUE; // 不会出现Boss
		bossHp = 0;
	}

	@Override
	protected void setDifficultyIncrease() {
		increaseDifficulty = false;
	}

	@Override
	public void increaseDifficulty(int currentTime, int currentScore) {
		// 简单模式难度不随时间增加
	}

	@Override
	public String getDifficultyName() {
		return "简单";
	}
}
