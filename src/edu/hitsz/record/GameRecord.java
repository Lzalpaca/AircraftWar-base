package edu.hitsz.record;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GameRecord
{
	private String userName;
	private int score;
	private LocalDateTime time;
	private int difficulty; // 添加难度字段
	public static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"); // 修改时间格式

	public GameRecord(String userName, int score, LocalDateTime time, int difficulty) // 添加难度参数
	{
		this.userName = userName;
		this.score = score;
		this.time = time;
		this.difficulty = difficulty;
	}

	public GameRecord(String csvLine)
	{
		String[] parts = csvLine.split(",");
		this.userName = parts[0];
		this.score = Integer.parseInt(parts[1]);
		// 使用完整的日期时间格式解析
		this.time = LocalDateTime.parse(parts[2], formatter);
		if (parts.length > 3) {
			this.difficulty = Integer.parseInt(parts[3]);
		} else {
			this.difficulty = 2; // 默认普通难度
		}
	}

	public String toString()
	{
		return this.userName + "," + this.score + "," + this.time.format(formatter) + "," + this.difficulty;
	}

	// 添加getter和setter方法
	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public LocalDateTime getTime() {
		return time;
	}

	public void setTime(LocalDateTime time) {
		this.time = time;
	}

	public int getDifficulty() {
		return difficulty;
	}

	public void setDifficulty(int difficulty) {
		this.difficulty = difficulty;
	}
}