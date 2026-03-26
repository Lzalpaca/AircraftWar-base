package edu.hitsz.bullet;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;

import java.util.LinkedList;
import java.util.List;

public class ScatteringShoot implements ShootStrategy
{
	@Override
	public List<BaseBullet> shoot(AbstractAircraft aircraft, int shootNum) {
		List<BaseBullet> res = new LinkedList<>();
		int x = aircraft.getLocationX();
		int y = aircraft.getLocationY() + aircraft.getDirection() * 2;
		int speedY = aircraft.getSpeedY() + aircraft.getDirection() * 5;
		BaseBullet bullet;
		for (int i = 0; i < shootNum; i++) {
			if (aircraft instanceof HeroAircraft) {
				bullet = new HeroBullet(x + (i * 2 - shootNum + 1) * 10,
						y + aircraft.getDirection() * 10,
						i * 2 - shootNum + 1,
						speedY,
						aircraft.getPower());
			} else {
				bullet = new EnemyBullet(x + (i * 2 - shootNum + 1) * 10,
						y + aircraft.getDirection() * 10,
						i * 2 - shootNum + 1,
						speedY,
						aircraft.getPower());
			}
			res.add(bullet);
		}
		return res;
	}
}
