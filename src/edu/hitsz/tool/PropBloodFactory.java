package edu.hitsz.tool;

public class PropBloodFactory implements ToolFactory {
	@Override
	public AbstractTool createTool(int locationX, int locationY, int speedX, int speedY) {
		return new PropBlood(locationX, locationY, speedX, speedY);
	}
}
