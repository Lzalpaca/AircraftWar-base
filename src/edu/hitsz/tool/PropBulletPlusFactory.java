package edu.hitsz.tool;

public class PropBulletPlusFactory implements ToolFactory {
	@Override
	public AbstractTool createTool(int locationX, int locationY, int speedX, int speedY) {
		return new PropBulletPlus(locationX, locationY, speedX, speedY);
	}
}
