package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.tool.*;

import java.util.LinkedList;
import java.util.List;

public class EliteEnemy extends AbstractEnemyAircraft implements EnemyAircraft
{

	public EliteEnemy(int locationX, int locationY, int speedX, int speedY, int hp)
	{
		super(locationX, locationY, speedX, speedY, hp);
		this.shootNum = 1;
		this.power = 15;
		this.direction = 1;
		this.dropToolPercent = 50;
	}

	@Override
	public void forward()
	{
		super.forward();
		// 判定 y 轴向下飞行出界
		if (locationY >= Main.WINDOW_HEIGHT )
		{
			vanish();
		}
		if (locationX >= Main.WINDOW_WIDTH || locationX <= 0)
		{
			speedX *= -1;
		}
	}

	@Override
	protected void handleBombEffect() {
		this.vanish();
	}
}
