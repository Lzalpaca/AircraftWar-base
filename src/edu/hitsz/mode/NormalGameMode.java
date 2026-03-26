package edu.hitsz.mode;

public class NormalGameMode extends AbstractGameMode {

	@Override
	protected void setBasicParameters() {
		enemyMaxNumber = 5;
		eliteEnemyPercent = 30;
		cycleDuration = 600;
	}

	@Override
	protected void setEnemyParameters() {
		mobHp = 30;
		eliteHp = 60;
		superEliteHp = 100;
	}

	@Override
	protected void setBossParameters() {
		hasBoss = true;
		bossScoreThreshold = 200;
		bossHp = 300;
	}

	@Override
	protected void setDifficultyIncrease() {
		increaseDifficulty = true;
	}

	@Override
	public void increaseDifficulty(int currentTime, int currentScore) {
		// 每30秒增加一次难度
		if (currentTime % 30000 == 0 && currentTime > 0) {
			enemyMaxNumber += 1;
			eliteEnemyPercent += 5;
			mobHp += 5;
			eliteHp += 10;
			superEliteHp += 15;

			System.out.print("提高难度：");
			System.out.print("敌机最大数量: " + enemyMaxNumber);
			System.out.print("精英敌机概率: " + eliteEnemyPercent + "%");
		}

		// 每次Boss出现后提升Boss出现阈值，但不提升Boss血量
		if (currentScore > bossScoreThreshold) {
			bossScoreThreshold += 200;
		}
	}

	@Override
	public String getDifficultyName() {
		return "普通";
	}
}
