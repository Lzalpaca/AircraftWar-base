package edu.hitsz.frame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SetDifficulty {
	private JButton easyButton;
	private JButton commonButton;
	private JButton difficultButton;
	private JTextField setDifficultyTextField;
	private JCheckBox soundCheckBox;
	private JPanel mainPanel;

	private int selectedDifficulty = 1;
	private boolean soundEnabled = true;

	public SetDifficulty() {
		// 确保组件已经绑定
		ensureComponentsBound();

		// 设置文本框为不可编辑
		setDifficultyTextField.setEditable(false);
		setDifficultyTextField.setHorizontalAlignment(JTextField.CENTER);

		// 设置按钮颜色 - 使用更明显的颜色
		setupButtonColors();

		easyButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				selectedDifficulty = 1;
				startGame();
			}
		});

		commonButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				selectedDifficulty = 2;
				startGame();
			}
		});

		difficultButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				selectedDifficulty = 3;
				startGame();
			}
		});

		soundCheckBox.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				soundEnabled = soundCheckBox.isSelected();
			}
		});
	}

	/**
	 * 确保所有组件正确绑定
	 */
	private void ensureComponentsBound() {
		// 如果mainPanel为null，尝试重新创建
		if (mainPanel == null) {
			System.err.println("警告: mainPanel 为 null，尝试重新创建");
			createComponentsManually();
			return;
		}

		// 检查关键组件是否绑定
		if (easyButton == null || commonButton == null || difficultButton == null) {
			System.err.println("警告: 按钮组件未正确绑定");
			findComponentsInPanel();
		}
	}

	/**
	 * 手动创建组件（备用方法）
	 */
	private void createComponentsManually() {
		mainPanel = new JPanel(new GridLayout(5, 1));
		mainPanel.setPreferredSize(new Dimension(500, 400));

		// 创建文本框
		setDifficultyTextField = new JTextField("请选择游戏难度");
		setDifficultyTextField.setEditable(false);
		setDifficultyTextField.setHorizontalAlignment(JTextField.CENTER);
		setDifficultyTextField.setFont(new Font("微软雅黑", Font.BOLD, 16));
		mainPanel.add(setDifficultyTextField);

		// 创建复选框
		soundCheckBox = new JCheckBox("是否打开声音", true);
		soundCheckBox.setFont(new Font("微软雅黑", Font.PLAIN, 14));
		mainPanel.add(soundCheckBox);

		// 创建按钮
		easyButton = createStyledButton("简单");
		commonButton = createStyledButton("普通");
		difficultButton = createStyledButton("困难");

		mainPanel.add(easyButton);
		mainPanel.add(commonButton);
		mainPanel.add(difficultButton);
	}

	/**
	 * 创建样式化的按钮
	 */
	private JButton createStyledButton(String text) {
		JButton button = new JButton(text);
		button.setFont(new Font("微软雅黑", Font.BOLD, 14));
		button.setBackground(Color.BLACK);
		button.setForeground(Color.WHITE);
		button.setPreferredSize(new Dimension(200, 50));
		button.setFocusPainted(false);
		return button;
	}

	/**
	 * 在面板中查找组件
	 */
	private void findComponentsInPanel() {
		Component[] components = mainPanel.getComponents();
		for (Component comp : components) {
			if (comp instanceof JButton) {
				JButton button = (JButton) comp;
				switch (button.getText()) {
					case "简单":
						easyButton = button;
						break;
					case "普通":
						commonButton = button;
						break;
					case "困难":
						difficultButton = button;
						break;
				}
			} else if (comp instanceof JTextField) {
				setDifficultyTextField = (JTextField) comp;
			} else if (comp instanceof JCheckBox) {
				soundCheckBox = (JCheckBox) comp;
			}
		}
	}

	/**
	 * 设置按钮颜色
	 */
	private void setupButtonColors() {
		if (easyButton != null) {
			easyButton.setBackground(Color.BLACK);
			easyButton.setForeground(Color.WHITE);
		}
		if (commonButton != null) {
			commonButton.setBackground(Color.BLACK);
			commonButton.setForeground(Color.WHITE);
		}
		if (difficultButton != null) {
			difficultButton.setBackground(Color.BLACK);
			difficultButton.setForeground(Color.WHITE);
		}
	}

	private void startGame() {
		System.out.println("开始游戏 - 难度: " + selectedDifficulty + ", 音效: " + soundEnabled);

		// 通过CardLayout切换到游戏界面
		if (mainPanel.getParent() != null && mainPanel.getParent().getLayout() instanceof CardLayout) {
			CardLayout layout = (CardLayout) mainPanel.getParent().getLayout();
			layout.show(mainPanel.getParent(), "Game");
		}

		// 通知主窗口开始游戏
		SwingUtilities.invokeLater(() -> {
			Window topLevel = SwingUtilities.getWindowAncestor(mainPanel);
			if (topLevel instanceof MainWindow) {
				((MainWindow) topLevel).startGame(selectedDifficulty, soundEnabled);
			}
		});
	}

	public JPanel getMainPanel() {
		// 确保返回的面板不为null
		if (mainPanel == null) {
			createComponentsManually();
		}
		return mainPanel;
	}

	public int getSelectedDifficulty() {
		return selectedDifficulty;
	}

	public boolean isSoundEnabled() {
		return soundEnabled;
	}

	/**
	 * 调试方法：打印组件状态
	 */
	public void printComponentStatus() {
		System.out.println("mainPanel: " + (mainPanel != null ? "已初始化" : "null"));
		System.out.println("easyButton: " + (easyButton != null ? "已绑定" : "null"));
		System.out.println("commonButton: " + (commonButton != null ? "已绑定" : "null"));
		System.out.println("difficultButton: " + (difficultButton != null ? "已绑定" : "null"));
		System.out.println("setDifficultyTextField: " + (setDifficultyTextField != null ? "已绑定" : "null"));
		System.out.println("soundCheckBox: " + (soundCheckBox != null ? "已绑定" : "null"));
	}

	/**
	 * 测试方法
	 */
	public static void main(String[] args) {
		JFrame frame = new JFrame("测试难度选择");
		SetDifficulty setDifficulty = new SetDifficulty();

		// 打印组件状态用于调试
		setDifficulty.printComponentStatus();

		frame.setContentPane(setDifficulty.getMainPanel());
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.pack();
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
	}
}