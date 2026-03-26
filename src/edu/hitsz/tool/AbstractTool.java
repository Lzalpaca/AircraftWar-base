package edu.hitsz.tool;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;

import java.util.List;

public abstract class AbstractTool extends AbstractFlyingObject
{
	public AbstractTool(int locationX, int locationY, int speedX, int speedY)
	{
		super(locationX, locationY, speedX, speedY);
	}

	@Override
	public void forward() {
		super.forward();

		if (locationY <= 0 )
		{
			vanish();
		}
	}

	@Override
	public abstract void vanish();

	public abstract void supply(HeroAircraft heroAircraft);
}
