package edu.hitsz.tool;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.LoopShoot;

import java.util.List;

public class PropBulletPlus extends AbstractTool implements Tool
{
	public PropBulletPlus(int locationX, int locationY, int speedX, int speedY)
	{
		super(locationX, locationY, speedX, speedY);
	}

	public void vanish()
	{
		isValid = false;
	}

	public void supply(HeroAircraft heroAircraft) {
		heroAircraft.setShootNum(20);
		heroAircraft.setShootStrategy(new LoopShoot());
		System.out.println("prop-bulletPlus supply.");
	}
}
