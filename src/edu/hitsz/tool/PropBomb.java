package edu.hitsz.tool;

import edu.hitsz.aircraft.HeroAircraft;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.ScatteringShoot;
import edu.hitsz.bullet.LoopShoot;

import java.util.List;

public class PropBomb extends AbstractTool implements Tool
{
	public PropBomb(int locationX, int locationY, int speedX, int speedY)
	{
		super(locationX, locationY, speedX, speedY);
	}

	public void vanish()
	{
		isValid = false;
	}

	public void supply(HeroAircraft heroAircraft) {
		if (heroAircraft.getGame() != null) {
			heroAircraft.getGame().triggerBombEffect();
		}
		System.out.println("prop-bomb supply.");
	}
}
