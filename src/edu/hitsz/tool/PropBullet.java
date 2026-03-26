package edu.hitsz.tool;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.ScatteringShoot;

import java.util.List;

public class PropBullet extends AbstractTool implements Tool
{
	public PropBullet(int locationX, int locationY, int speedX, int speedY)
	{
		super(locationX, locationY, speedX, speedY);
	}

	public void vanish()
	{
		isValid = false;
	}

	public void supply(HeroAircraft heroAircraft) {
		heroAircraft.setShootNum(3);
		heroAircraft.setShootStrategy(new ScatteringShoot());
		System.out.println("prop-bullet supply.");
	}
}
