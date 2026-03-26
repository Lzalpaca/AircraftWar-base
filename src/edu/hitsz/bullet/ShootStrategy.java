package edu.hitsz.bullet;

import edu.hitsz.aircraft.AbstractAircraft;

import java.util.List;

public interface ShootStrategy
{
	List<BaseBullet> shoot(AbstractAircraft aircraft, int shootNum);
}
