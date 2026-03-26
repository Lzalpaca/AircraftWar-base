package edu.hitsz.aircraft;

public class EliteEnemyFactory implements EnemyAircraftFactory
{
	@Override
	public AbstractEnemyAircraft createEnemyAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
		return new EliteEnemy(locationX, locationY, speedX, speedY, hp);
	}
}
