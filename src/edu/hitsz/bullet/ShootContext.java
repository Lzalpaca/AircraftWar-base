package edu.hitsz.bullet;

import edu.hitsz.aircraft.AbstractAircraft;

import java.util.List;

public class ShootContext
{
	private ShootStrategy strategy;

	public ShootContext(ShootStrategy strategy) {
		this.strategy = strategy;
	}

	public void setStrategy(ShootStrategy strategy) {
		this.strategy = strategy;
	}

	public List<BaseBullet> executeStrategy(AbstractAircraft aircraft, int shootNum) {
		return strategy.shoot(aircraft, shootNum);
	}
}
