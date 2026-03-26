package edu.hitsz.tool;

public interface ToolFactory
{
	AbstractTool createTool(int locationX, int locationY, int speedX, int speedY);
}
