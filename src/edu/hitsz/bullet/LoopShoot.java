package edu.hitsz.bullet;

import edu.hitsz.aircraft.AbstractAircraft;
import edu.hitsz.aircraft.HeroAircraft;

import java.util.LinkedList;
import java.util.List;

public class LoopShoot implements ShootStrategy
{
	@Override
	public List<BaseBullet> shoot(AbstractAircraft aircraft, int shootNum) {
		List<BaseBullet> res = new LinkedList<>();
		int x = aircraft.getLocationX();
		int y = aircraft.getLocationY() + aircraft.getDirection() * 2;
		int speedY = aircraft.getSpeedY() + aircraft.getDirection() * 5;
		BaseBullet bullet;
		for (int i = 0; i < shootNum; i++) {
			double angle = 2 * Math.PI * i / shootNum;
			if (aircraft instanceof HeroAircraft) {
				bullet = new HeroBullet(x,
						y + aircraft.getDirection() * 10,
						(int)(10 * Math.cos(angle)),
						(int)(10 * Math.sin(angle)) + aircraft.getDirection() * 2,
						aircraft.getPower());
			} else {
				bullet = new EnemyBullet(x,
						y + aircraft.getDirection() * 10,
						(int)(10 * Math.cos(angle)),
						(int)(10 * Math.sin(angle)) + aircraft.getDirection() * 2,
						aircraft.getPower());
			}
			res.add(bullet);
		}
		return res;
	}
}
