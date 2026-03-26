package edu.hitsz.aircraft;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import edu.hitsz.bullet.ShootContext;
import edu.hitsz.bullet.ShootStrategy;
import edu.hitsz.bullet.StraightShoot;

import java.util.List;

/**
 * 所有种类飞机的抽象父类：
 * 敌机（BOSS, ELITE, MOB），英雄飞机
 *
 * @author hitsz
 */
public abstract class AbstractAircraft extends AbstractFlyingObject {
    /**
     * 生命值
     */
    protected int maxHp;
    protected int hp;
	protected int direction;
	protected int power;
	protected int shootNum;
	protected ShootContext shootContext;

    public AbstractAircraft(int locationX, int locationY, int speedX, int speedY, int hp) {
        super(locationX, locationY, speedX, speedY);
        this.hp = hp;
        this.maxHp = hp;
		shootContext = new ShootContext(new StraightShoot());
    }

    public void decreaseHp(int decrease){
        hp -= decrease;

        if (hp <= 0) {
            hp=0;
            vanish();
        }

		if (hp > maxHp) {
			hp = maxHp;
		}
    }

    public int getHp() {
        return hp;
    }

	public int getDirection() {
		return direction;
	}

	public int getPower() {
		return power;
	}

    public List<BaseBullet> shoot() {
		return shootContext.executeStrategy(this, shootNum);
	}

	public void setShootStrategy(ShootStrategy strategy) {
		shootContext.setStrategy(strategy);
	}
}


