package edu.hitsz.tool;

import edu.hitsz.bullet.BaseBullet;
import edu.hitsz.basic.AbstractFlyingObject;
import java.util.ArrayList;
import java.util.List;

/**
 * 炸弹主题 - 观察者模式的主题类
 * 当炸弹爆炸时通知所有注册的观察者
 */
public class BombSubject {
	// 观察者列表
	private List<BombObserver> observers = new ArrayList<>();

	// 注册观察者
	public void addObserver(BombObserver observer) {
		if (!observers.contains(observer)) {
			observers.add(observer);
		}
	}

	// 移除观察者
	public void removeObserver(BombObserver observer) {
		observers.remove(observer);
	}

	// 通知所有观察者
	public void notifyAllObservers() {
		// 使用副本避免并发修改异常
		List<BombObserver> observersCopy = new ArrayList<>(observers);
		for (BombObserver observer : observersCopy) {
			observer.update();
		}
	}

	// 清空观察者
	public void clearObservers() {
		observers.clear();
	}

	// 获取观察者数量
	public int getObserverCount() {
		return observers.size();
	}
}