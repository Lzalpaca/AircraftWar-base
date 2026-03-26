package edu.hitsz.tool;

public class PropBulletFactory implements ToolFactory {
	@Override
	public AbstractTool createTool(int locationX, int locationY, int speedX, int speedY) {
		return new PropBullet(locationX, locationY, speedX, speedY);
	}
}
