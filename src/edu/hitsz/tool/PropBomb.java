package edu.hitsz.tool;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;

import java.util.List;

public class PropBoom extends AbstractTool
{
	public PropBoom(int locationX, int locationY, int speedX, int speedY)
	{
		super(locationX, locationY, speedX, speedY);
	}

	public void vanish()
	{
		System.out.println("Prop-Boom Supple");
		isValid = false;
	}
}
