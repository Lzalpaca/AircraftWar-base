package edu.hitsz.aircraft;

import edu.hitsz.application.Main;
import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.EnemyBullet;
import edu.hitsz.bullet.HeroBullet;
import edu.hitsz.tool.*;

import java.util.LinkedList;
import java.util.List;

public abstract class AbstractEnemyAircraft extends AbstractAircraft implements BombObserver, EnemyAircraft
{
	protected int dropToolPercent;
	protected boolean bombAffected = true;

	public AbstractEnemyAircraft(int locationX, int locationY, int speedX, int speedY, int hp)
	{
		super(locationX, locationY, speedX, speedY, hp);
	}

	public AbstractTool dropTool()
	{
		AbstractTool tool;
		ToolFactory toolFactory;
		if (Math.random() * 100 < dropToolPercent) {
			double rand = Math.random() * 100;
			if (rand < 10) {
				int x = this.getLocationX();
				int y = this.getLocationY();
				int speedX = 0;
				int speedY = 2;
				toolFactory = new PropBulletPlusFactory();
				tool = toolFactory.createTool(x, y, speedX, speedY);
			} else if (rand < 34 && rand > 10) {
				int x = this.getLocationX();
				int y = this.getLocationY();
				int speedX = 0;
				int speedY = 2;
				toolFactory = new PropBulletFactory();
				tool = toolFactory.createTool(x, y, speedX, speedY);
			} else if (rand > 67) {
				int x = this.getLocationX();
				int y = this.getLocationY();
				int speedX = 0;
				int speedY = 2;
				toolFactory = new PropBombFactory();
				tool = toolFactory.createTool(x, y, speedX, speedY);
			} else {
				int x = this.getLocationX();
				int y = this.getLocationY();
				int speedX = 0;
				int speedY = 2;
				toolFactory = new PropBloodFactory();
				tool = toolFactory.createTool(x, y, speedX, speedY);
			}
			return tool;
		} else {
			return null;
		}
	}

	@Override
	public void update() {
		if (bombAffected) {
			handleBombEffect();
		}
	}

	/**
	 * 处理炸弹效果 - 由子类重写
	 */
	protected abstract void handleBombEffect();

	/**
	 * 设置是否受炸弹影响
	 */
	public void setBombAffected(boolean affected) {
		this.bombAffected = affected;
	}
}
