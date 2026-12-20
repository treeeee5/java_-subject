
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class BlockMovingByKeyFrame extends JFrame {
    private JLabel infoLabel = new JLabel("상하좌우 키로 블록 이동시킬 수 있습니다. - 이민형 23011795 - 이동 횟수: 0");

    public BlockMovingByKeyFrame() {
        super("10장_스윙_이민형_23011795"); 
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container c = getContentPane();
        c.add(infoLabel, BorderLayout.NORTH);
        MyPanel gridPanel = new MyPanel();
        c.add(gridPanel, BorderLayout.CENTER);
        setVisible(true);

        gridPanel.setFocusable(true);
        gridPanel.requestFocus();
    }

    class MyPanel extends JPanel {
        private final static int ROWS = 5, COLS = 5; 
        private JLabel labels[][] = new JLabel[ROWS][COLS];
        private int curCol = 2, curRow = 2; 
        private int moveCount = 0;          
        private int color=0;
        private final static Color[] BLOCKCOLOR = {Color.BLUE,Color.CYAN,Color.GRAY,Color.MAGENTA}; 
        private final static Color LINECOLOR = Color.PINK;  
        private final static Color BASECOLOR = Color.WHITE;  

        public MyPanel() {
            setLayout(new GridLayout(ROWS, COLS, 1, 1)); 
            setBackground(LINECOLOR);
            for (int i = 0; i < labels.length; i++) {
                for (int j = 0; j < labels[i].length; j++) {
                    labels[i][j] = new JLabel();
                    labels[i][j].setOpaque(true);
                    labels[i][j].setBackground(BASECOLOR);
                    add(labels[i][j]);
                }
            }

            labels[curRow][curCol].setBackground(BLOCKCOLOR[color]);

            this.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    int key = e.getKeyCode();
                    switch (key) {
                        case KeyEvent.VK_LEFT:
                            if (curCol == 0) break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curCol--;
                            moveCount++;
                            break;
                        case KeyEvent.VK_RIGHT:
                            if (curCol == COLS - 1) break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curCol++;
                            moveCount++;
                            break;
                        case KeyEvent.VK_UP:
                            if (curRow == 0) break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curRow--;
                            moveCount++;
                            break;
                        case KeyEvent.VK_DOWN:
                            if (curRow == ROWS - 1) break;
                            labels[curRow][curCol].setBackground(BASECOLOR);
                            curRow++;
                            moveCount++;
                            break;
                        case KeyEvent. VK_SPACE:
                        	color=(color+1)%4;
                        	labels[curRow][curCol].setBackground(BLOCKCOLOR[color]);
                        	break;
                        default:
                            return;
                    }

                    labels[curRow][curCol].setBackground(BLOCKCOLOR[color]);
                    infoLabel.setText("상하좌우 키로 블록 이동시킬 수 있습니다. - 이민형 23011795 - 이동 횟수: " + moveCount);
                    ((Component) e.getSource()).repaint();
                }
            });
        }
    }

    public static void main(String[] args) {
        new BlockMovingByKeyFrame();
    }
}