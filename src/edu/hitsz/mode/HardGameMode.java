package edu.hitsz.mode;

/**
 * 困难难度 - 模板模式的具体实现
 */
public class HardGameMode extends AbstractGameMode {
	private int bossAppearCount = 0;

	@Override
	protected void setBasicParameters() {
		enemyMaxNumber = 7;
		eliteEnemyPercent = 40;
		cycleDuration = 400;
	}

	@Override
	protected void setEnemyParameters() {
		mobHp = 40;
		eliteHp = 80;
		superEliteHp = 120;
	}

	@Override
	protected void setBossParameters() {
		hasBoss = true;
		bossScoreThreshold = 150;
		bossHp = 400;
	}

	@Override
	protected void setDifficultyIncrease() {
		increaseDifficulty = true;
	}

	@Override
	public void increaseDifficulty(int currentTime, int currentScore) {
		// 每20秒增加一次难度
		if (currentTime % 20000 == 0 && currentTime > 0) {
			enemyMaxNumber += 1;
			eliteEnemyPercent += 8;
			mobHp += 8;
			eliteHp += 15;
			superEliteHp += 20;
			cycleDuration = Math.max(200, cycleDuration - 20); // 最小200ms

			System.out.print("提高难度:");
			System.out.print("敌机最大数量: " + enemyMaxNumber);
			System.out.print("精英敌机概率: " + eliteEnemyPercent + "%");
			System.out.print("敌机产生周期: " + cycleDuration + "ms");
		}

		// 每次Boss出现后提升Boss出现阈值和血量
		if (currentScore > bossScoreThreshold) {
			bossScoreThreshold += 150;
			bossHp += 100; // 每次Boss出现提升血量
			bossAppearCount++;
			System.out.println("Boss出现次数: " + bossAppearCount + ", Boss血量: " + bossHp);
		}
	}

	@Override
	public String getDifficultyName() {
		return "困难";
	}
}
