package edu.hitsz.aircraft;

public class BossEnemyFactory implements EnemyAircraftFactory
{
	@Override
	public AbstractEnemyAircraft createEnemyAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
		return new BossEnemy(locationX, locationY, speedX, speedY, hp);
	}
}
