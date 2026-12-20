package javapr1;

import java.awt.Color;
import java.awt.Point;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class BlockCreationAndDraggingFrame extends JFrame {
    private int blockCount = 0;

    public BlockCreationAndDraggingFrame() {
        super("블록 생성 및 드래깅 배치");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        MyPanel contentPane = new MyPanel();
        setContentPane(contentPane);
        setVisible(true);

        contentPane.setFocusable(true);
        contentPane.requestFocus();
    }

    class MyPanel extends JPanel {
        private MyMouse ml = new MyMouse();

        public MyPanel() {
            setLayout(null);
            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    char c = e.getKeyChar();

                    // 'c' 키를 누르면 모든 블록 삭제
                    if (c == 'c') {
                        MyPanel.this.removeAll();
                        blockCount = 0;
                        MyPanel.this.repaint();
                        return;
                    }

                    if (c != 'm')
                        return;

                    JLabel la = new JLabel();
                    la.setSize(80, 80);
                    la.setLocation(100, 100);
                    la.setOpaque(true);
                    int r = (int)(Math.random()*256);
                    int g = (int)(Math.random()*256);
                    int b = (int)(Math.random()*256);
                    la.setBackground(new Color(r,g,b));
                    la.addMouseListener(ml);
                    la.addMouseMotionListener(ml);

                    // 생성 순서대로 블록 가운데에 번호를 검은색으로 표시
                    blockCount++;
                    la.setText(String.valueOf(blockCount));
                    la.setHorizontalAlignment(SwingConstants.CENTER);
                    la.setForeground(Color.BLACK);

                    MyPanel.this.add(la);
                    MyPanel.this.setComponentZOrder(la, 0);
                    MyPanel.this.repaint();
                }
            });
        }

        class MyMouse extends MouseAdapter {
            private Point pressedP = null;

            @Override
            public void mousePressed(MouseEvent e) {
                pressedP = e.getPoint();
                JLabel la = (JLabel)e.getSource();

                //누른 블록을 다른 블록들 위로 가져오기
                MyPanel.this.setComponentZOrder(la, 0);
                //누르고 있는 블록에 테두리로 선택 강조
                la.setBorder(BorderFactory.createLineBorder(Color.BLACK, 3));
                MyPanel.this.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                JLabel la = (JLabel)e.getSource();
                la.setBorder(null);
                MyPanel.this.requestFocus();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                //블록을 더블클릭하면 해당 블록 삭제
                if (e.getClickCount() == 2) {
                    JLabel la = (JLabel)e.getSource();
                    MyPanel.this.remove(la);
                    MyPanel.this.repaint();
                }
            }

            @Override
            public void mouseDragged(MouseEvent e) {
                Point draggedP = e.getPoint();
                int distX = draggedP.x - pressedP.x;
                int distY = draggedP.y - pressedP.y;
                JLabel la = (JLabel)e.getSource();
                la.setLocation(la.getX() + distX, la.getY() + distY);
            }
        }
    }

    public static void main(String[] args) {
        new BlockCreationAndDraggingFrame();
    }
}