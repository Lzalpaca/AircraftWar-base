package edu.hitsz.application;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;

public class MusicThread extends Thread {
	private String filename;
	private AudioInputStream audioStream;
	private Clip clip;
	private boolean loop = false;
	private volatile boolean running = true;
	private volatile boolean paused = false;

	public MusicThread(String filename) {
		this.filename = filename;
	}

	public MusicThread(String filename, boolean loop) {
		this.filename = filename;
		this.loop = loop;
	}

	@Override
	public void run() {
		try {
			audioStream = AudioSystem.getAudioInputStream(new File(filename));
			AudioFormat format = audioStream.getFormat();
			DataLine.Info info = new DataLine.Info(Clip.class, format);
			clip = (Clip) AudioSystem.getLine(info);
			clip.open(audioStream);

			if (loop) {
				clip.loop(Clip.LOOP_CONTINUOUSLY);
			} else {
				clip.start();
			}

			// 等待播放完成（非循环音效）
			if (!loop) {
				while (!clip.isRunning()) {
					Thread.sleep(10);
				}
				while (clip.isRunning() && running) {
					Thread.sleep(10);
				}
			} else {
				// 循环音效，等待停止信号
				while (running) {
					if (paused) {
						Thread.sleep(100);
						continue;
					}
					if (!clip.isRunning()) {
						break;
					}
					Thread.sleep(100);
				}
			}

			clip.close();
			audioStream.close();

		} catch (UnsupportedAudioFileException | IOException | LineUnavailableException | InterruptedException e) {
			System.err.println("播放音效错误: " + e.getMessage());
		}
	}

	public void stopMusic() {
		running = false;
		if (clip != null && clip.isRunning()) {
			clip.stop();
		}
	}

	public void pauseMusic() {
		paused = true;
		if (clip != null && clip.isRunning()) {
			clip.stop();
		}
	}

	public void resumeMusic() {
		paused = false;
		if (clip != null && !clip.isRunning() && running) {
			if (loop) {
				clip.loop(Clip.LOOP_CONTINUOUSLY);
			} else {
				clip.start();
			}
		}
	}

	public boolean isPlaying() {
		return clip != null && clip.isRunning();
	}
}