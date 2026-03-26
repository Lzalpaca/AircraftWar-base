package edu.hitsz.record;

import java.util.List;

public interface GameRecordDao {
	List<GameRecord> getAllRecords();
	void printAllRecords();
	void loadRecords();
	void saveRecords();
	void addRecord(GameRecord record);
	void deleteRecord(int index); // 新增删除方法
	void sortRecords();
	void clearRecords();
}