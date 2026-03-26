package edu.hitsz.tool;

public class PropBombFactory implements ToolFactory {
	@Override
	public AbstractTool createTool(int locationX, int locationY, int speedX, int speedY) {
		return new PropBomb(locationX, locationY, speedX, speedY);
	}
}
