package edu.hitsz.aircraft;

public interface EnemyAircraftFactory
{
	AbstractEnemyAircraft createEnemyAircraft(int locationX, int locationY, int speedX, int speedY, int hp);
}
