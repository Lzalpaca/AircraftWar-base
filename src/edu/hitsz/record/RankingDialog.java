package edu.hitsz.record;

import edu.hitsz.application.Main;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class RankingDialog extends JDialog {
	private JTable rankingTable;
	private DefaultTableModel tableModel;
	private JButton deleteButton;
	private JButton closeButton;
	private JPanel mainPanel;
	private int difficulty;

	private GameRecordDao recordDao;

	public RankingDialog(Frame owner, int difficulty) {
		super(owner, "排行榜 - " + getDifficultyName(difficulty), true);
		this.difficulty = difficulty;

		initialize();
		loadRecords();
	}

	private void initialize() {
		// 确保mainPanel不为null
		if (mainPanel == null) {
			mainPanel = new JPanel(new BorderLayout());
		}

		setContentPane(mainPanel);
		setSize(500, 400); // 增加宽度以显示更多列
		setLocationRelativeTo(getOwner());

		// 初始化表格 - 添加难度列
		String[] columnNames = {"排名", "玩家名称", "分数", "时间", "难度"};
		tableModel = new DefaultTableModel(columnNames, 0) {
			@Override
			public boolean isCellEditable(int row, int column) {
				return false;
			}
		};
		rankingTable = new JTable(tableModel);
		JScrollPane scrollPane = new JScrollPane(rankingTable);
		mainPanel.add(scrollPane, BorderLayout.CENTER);

		// 创建按钮面板
		JPanel buttonPanel = new JPanel();
		deleteButton = new JButton("删除记录");
		closeButton = new JButton("关闭");
		buttonPanel.add(deleteButton);
		buttonPanel.add(closeButton);
		mainPanel.add(buttonPanel, BorderLayout.SOUTH);

		// 按钮事件
		deleteButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				deleteSelectedRecord();
			}
		});

		closeButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});

		// 创建记录管理器 - 使用统一文件
		recordDao = new GameRecordDaolmpl(getRecordFilePath());
	}

	private void loadRecords() {
		tableModel.setRowCount(0);
		List<GameRecord> records = recordDao.getAllRecords();

		// 按分数降序排序
		recordDao.sortRecords();

		int rank = 1;
		for (GameRecord record : records) {
			// 显示所有记录，不按难度过滤
			Object[] rowData = {
					rank++,
					record.getUserName(),
					record.getScore(),
					record.getTime().format(GameRecord.formatter),
					getDifficultyName(record.getDifficulty())
			};
			tableModel.addRow(rowData);
		}
	}

	private void deleteSelectedRecord() {
		int selectedRow = rankingTable.getSelectedRow();
		if (selectedRow != -1) {
			int confirm = JOptionPane.showConfirmDialog(
					this,
					"确定要删除这条记录吗？",
					"确认删除",
					JOptionPane.YES_NO_OPTION
			);

			if (confirm == JOptionPane.YES_OPTION) {
				// 实现删除逻辑
				recordDao.deleteRecord(selectedRow);
				recordDao.saveRecords();
				loadRecords();
				JOptionPane.showMessageDialog(this, "删除成功！");
			}
		} else {
			JOptionPane.showMessageDialog(this, "请先选择要删除的记录！");
		}
	}

	private static String getDifficultyName(int difficulty) {
		switch (difficulty) {
			case 1: return "简单";
			case 2: return "普通";
			case 3: return "困难";
			default: return "普通";
		}
	}

	// 使用统一的记录文件
	private static String getRecordFilePath() {
		return "src/edu/hitsz/record/records.csv";
	}
}