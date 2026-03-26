package edu.hitsz.record;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GameRecordDaolmpl implements GameRecordDao
{
	public String filePath = "src/edu/hitsz/record/records.csv"; // 统一文件路径
	public List<GameRecord> records;

	public GameRecordDaolmpl(String filePath) {
		this.filePath = filePath;
		this.records = new ArrayList<>();
		loadRecords();
	}

	public GameRecordDaolmpl(GameRecord record, String filePath) {
		this.filePath = filePath;
		this.records = new ArrayList<>();
		loadRecords();
		addRecord(record);
		sortRecords();
		saveRecords(); // 添加保存
	}

	public GameRecordDaolmpl(GameRecord record) {
		this.records = new ArrayList<>();
		loadRecords();
		addRecord(record);
		sortRecords();
		saveRecords(); // 添加保存
	}

	public List<GameRecord> getAllRecords()
	{
		return records;
	}

	@Override
	public void deleteRecord(int index) {
		if (index >= 0 && index < records.size()) {
			records.remove(index);
		}
	}

	@Override
	public void printAllRecords() {
		int i = 0;
		System.out.println("*********************************************");
		System.out.println("                  得分排行榜                  ");
		System.out.println("*********************************************");
		for (GameRecord record : records)
		{
			System.out.println("第" + (i+1) + "名:" + record.toString());
			i++;
		}
	}

	@Override
	public void loadRecords() {
		try{
			if (!Files.exists(Paths.get(filePath))) {
				System.out.println("记录文件不存在: " + filePath);
				// 创建目录和文件
				Files.createDirectories(Paths.get(filePath).getParent());
				Files.createFile(Paths.get(filePath));
				return;
			}

			List<String> lines = Files.readAllLines(Paths.get(filePath));
			for (String line : lines) {
				if (!line.trim().isEmpty()) {
					try {
						records.add(new GameRecord(line));
					} catch (Exception e) {
						System.err.println("解析记录行失败: " + line + ", 错误: " + e.getMessage());
					}
				}
			}
			System.out.println("成功加载 " + records.size() + " 条记录从 " + filePath);
		} catch (IOException e) {
			System.out.println("读取文件错误: " + e.getMessage());
		}
	}

	@Override
	public void saveRecords() {
		try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
			for (GameRecord record : records) {
				writer.println(record.toString());
			}
			System.out.println("成功保存 " + records.size() + " 条记录到 " + filePath);
		} catch(IOException e){
			System.out.println("写入文件错误: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public void addRecord(GameRecord record) {
		records.add(record);
		System.out.println("Add new record: " + record.toString());
	}

	@Override
	public void sortRecords()
	{
		// 按分数降序排序
		records.sort(Comparator.comparing(GameRecord::getScore).reversed());
	}

	@Override
	public void clearRecords() {
		records.clear();
	}
}