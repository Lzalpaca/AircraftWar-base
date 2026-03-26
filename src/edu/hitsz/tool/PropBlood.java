package edu.hitsz.tool;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;

import java.util.List;

public class PropBlood extends AbstractTool implements Tool
{
	public PropBlood(int locationX, int locationY, int speedX, int speedY)
	{
		super(locationX, locationY, speedX, speedY);
	}

	public void vanish()
	{
		isValid = false;
	}

	public void supply(HeroAircraft heroAircraft) {
		heroAircraft.decreaseHp(-30);
		System.out.println("prop-blood supply.");
	}
}
