package edu.hitsz.tool;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;

import java.util.List;

public class FireTool extends AbstractTool
{
	public FireTool(int locationX, int locationY, int speedX, int speedY)
	{
		super(locationX, locationY, speedX, speedY);
	}

	public void vanish()
	{
		System.out.println("FireToolSupple");
		isValid = false;
	}
}
