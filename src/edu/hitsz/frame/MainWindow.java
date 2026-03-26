package edu.hitsz.frame;

import edu.hitsz.application.Game;
import edu.hitsz.application.Main;
import edu.hitsz.frame.SetDifficulty;
import edu.hitsz.record.RankingDialog;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
	private CardLayout cardLayout;
	private JPanel cardPanel;
	private Game game;
	private SetDifficulty setDifficulty;

	public MainWindow() {
		setTitle("飞机大战");
		setSize(Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		// 初始化卡片布局
		cardLayout = new CardLayout();
		cardPanel = new JPanel(cardLayout);

		// 创建难度选择界面 - 添加空值检查
		try {
			setDifficulty = new SetDifficulty();
			JPanel difficultyPanel = setDifficulty.getMainPanel();

			// 检查面板是否为null
			if (difficultyPanel == null) {
				System.err.println("错误: SetDifficulty.getMainPanel() 返回 null");
				// 创建备用的简单界面
				difficultyPanel = createFallbackDifficultyPanel();
			}

			cardPanel.add(difficultyPanel, "Difficulty");
		} catch (Exception e) {
			System.err.println("创建难度选择界面时出错: " + e.getMessage());
			// 创建备用的简单界面
			JPanel fallbackPanel = createFallbackDifficultyPanel();
			cardPanel.add(fallbackPanel, "Difficulty");
		}

		// 初始显示难度选择界面
		cardLayout.show(cardPanel, "Difficulty");

		add(cardPanel);
	}

	/**
	 * 创建备用的难度选择界面
	 */
	private JPanel createFallbackDifficultyPanel() {
		JPanel panel = new JPanel();
		panel.setLayout(new GridLayout(4, 1));

		JLabel titleLabel = new JLabel("请选择游戏难度", JLabel.CENTER);
		panel.add(titleLabel);

		JButton easyButton = new JButton("简单");
		easyButton.addActionListener(e -> startGame(1, true));
		panel.add(easyButton);

		JButton commonButton = new JButton("普通");
		commonButton.addActionListener(e -> startGame(2, true));
		panel.add(commonButton);

		JButton difficultButton = new JButton("困难");
		difficultButton.addActionListener(e -> startGame(3, true));
		panel.add(difficultButton);

		return panel;
	}

	public void startGame(int difficulty, boolean soundEnabled) {
		try {
			// 创建游戏实例
			game = new Game(difficulty, soundEnabled);
			cardPanel.add(game, "Game");
			cardLayout.show(cardPanel, "Game");
			game.action();
		} catch (Exception e) {
			System.err.println("启动游戏时出错: " + e.getMessage());
			JOptionPane.showMessageDialog(this,
					"启动游戏时出错: " + e.getMessage(),
					"错误",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public void showRanking(int difficulty) {
		try {
			// 显示排行榜对话框
			RankingDialog rankingDialog = new RankingDialog(this, difficulty);
			rankingDialog.setVisible(true);
		} catch (Exception e) {
			System.err.println("显示排行榜时出错: " + e.getMessage());
			e.printStackTrace();
			JOptionPane.showMessageDialog(this,
					"显示排行榜时出错: " + e.getMessage(),
					"错误",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public void returnToMainMenu() {
		if (game != null) {
			game.stopGame();
		}
		cardLayout.show(cardPanel, "Difficulty");
	}
}