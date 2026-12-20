package javapr1;

import java.awt.*;
import javax.swing.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
 
public class Plate4x4Frame extends JFrame {
	private Color[] color = {
			Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN,
			Color.BLUE, Color.CYAN, Color.MAGENTA, Color.PINK,
			new Color(128, 0, 128),
			new Color(128, 64, 16),
			new Color(0, 0, 128),
			new Color(0, 128, 128),
			new Color(128, 128, 0),
			Color.LIGHT_GRAY, Color.GRAY, Color.BLACK
	};
	private JLabel[] label = new JLabel[16];
	private int[] colorIndex = new int[16];
	private int cnt = 0;
 
	public Plate4x4Frame() {
		super("4x4 Color 프레임 23011795 이민형");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
		Container c = getContentPane();
		c.setLayout(new GridLayout(4, 4));
 
		for (int i = 0; i < label.length; i++) {
			label[i] = new JLabel(Integer.toString(i));
			label[i].setOpaque(true);
			colorIndex[i] = i % color.length;
			label[i].setBackground(color[colorIndex[i]]);
 
			final int index = i; 
			label[i].addMouseListener(new MouseAdapter() {
				@Override
				public void mouseClicked(MouseEvent e) {
					int before = cnt;
					cnt = index; 
 
					
					colorIndex[cnt] = (colorIndex[cnt] + 1) % color.length;
					label[cnt].setBackground(color[colorIndex[cnt]]);
 
					showSelected(before, cnt);
					Plate4x4Frame.this.requestFocus(); 
				}
			});
 
			c.add(label[i]);
		}
 
		showSelected(0, 0);
 
		addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				int keyCode = e.getKeyCode();
				int before = cnt;
 
				switch (keyCode) {
					case KeyEvent.VK_UP:
						if (cnt >= 4)
							cnt -= 4;
						break;
					case KeyEvent.VK_DOWN:
						if (cnt < 12)
							cnt += 4;
						break;
					case KeyEvent.VK_LEFT:
						if (cnt > 0)
							cnt -= 1;
						break;
					case KeyEvent.VK_RIGHT:
						if (cnt < 15)
							cnt += 1;
						break;
					case KeyEvent.VK_ENTER:
						
						colorIndex[cnt] = (colorIndex[cnt] + 1) % color.length;
						label[cnt].setBackground(color[colorIndex[cnt]]);
						break;
					default:
						System.out.println("다른 키 누름: " + e.getKeyChar());
						break;
				}
 
				showSelected(before, cnt);
			}
		});
 
		setSize(400, 400);
		setVisible(true);
 
		
		setFocusable(true);
		requestFocus();
	}
 
	private void showSelected(int before, int current) {
		label[before].setBorder(null);
		
		label[current].setBorder(BorderFactory.createLineBorder(Color.WHITE, 4));
	}
 
	public static void main(String[] args) {
		new Plate4x4Frame();
	}
}
	
	
	