package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.bullet.LoopShoot;
import edu.hitsz.tool.*;

import java.util.LinkedList;
import java.util.List;

public class BossEnemy extends AbstractEnemyAircraft implements EnemyAircraft
{
	public BossEnemy(int locationX, int locationY, int speedX, int speedY, int hp)
	{
		super(locationX, locationY, speedX, speedY, hp);
		this.shootNum = 20;
		this.power = 15;
		this.direction = 1;
		this.dropToolPercent = 100;
		setShootStrategy(new LoopShoot());
	}

	@Override
	public void forward()
	{
		locationX += speedX;
		// 判定 y 轴向下飞行出界
		if (locationY <= Main.WINDOW_HEIGHT * 0.2 )
		{
			locationY += speedY;
		}
		if (locationX >= Main.WINDOW_WIDTH * 0.75 || locationX <= Main.WINDOW_WIDTH * 0.25)
		{
			speedX *= -1;
		}
	}

	@Override
	protected void handleBombEffect() {
	}
}
