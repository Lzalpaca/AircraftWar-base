package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.bullet.ScatteringShoot;
import edu.hitsz.tool.*;

import java.util.LinkedList;
import java.util.List;

public class SuperEliteEnemy extends AbstractEnemyAircraft implements EnemyAircraft
{

	public SuperEliteEnemy(int locationX, int locationY, int speedX, int speedY, int hp)
	{
		super(locationX, locationY, speedX, speedY, hp);
		this.shootNum = 3;
		this.power = 15;
		this.direction = 1;
		this.dropToolPercent = 60;
		setShootStrategy(new ScatteringShoot());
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

	protected void handleBombEffect() {
		this.decreaseHp(30); // 减少30点血量
	}

	/*
	@Override
	public List<BaseBullet> shoot()
	{
		List<BaseBullet> res = new LinkedList<>();
		int x = this.getLocationX();
		int y = this.getLocationY() + direction*2;
		int speedY = this.getSpeedY() + direction*5;
		BaseBullet bullet;
		for(int i=0; i<shootNum; i++)
		{
			bullet = new EnemyBullet(x + (i*2 - shootNum + 1)*10, y, i - 1, speedY, power);
			res.add(bullet);
		}
		return res;
	}
	*/

}
