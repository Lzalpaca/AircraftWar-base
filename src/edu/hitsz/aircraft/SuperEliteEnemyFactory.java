package edu.hitsz.aircraft;

public class SuperEliteEnemyFactory implements EnemyAircraftFactory
{
	@Override
	public AbstractEnemyAircraft createEnemyAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
		return new SuperEliteEnemy(locationX, locationY, speedX, speedY, hp);
	}
}
