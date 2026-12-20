import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MoneyChangerFrame extends JFrame {
   public MoneyChangerFrame() {
      setTitle("Money Changer - 이민형 23011795");
      setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      setContentPane(new MyPanel());

      setSize(300, 300);
      setVisible(true);
   }

   class MyPanel extends JPanel {
      private int [] unit = {50000, 10000, 1000, 500, 100, 50, 10, 1};
      private String [] text = {"오만원", "만원", "천원", "500원", "100원", "50원", "10원", "1원"};
      private JTextField source;
      private JTextField [] tf = new JTextField [8];
      private JLabel msg;

      public MyPanel() {
         setBackground(Color.YELLOW);
         setLayout(null);

         JLabel la = new JLabel("금액");
         la.setHorizontalAlignment(JLabel.RIGHT);
         la.setSize(50, 20);
         la.setLocation(20, 20);
         add(la);

         source = new JTextField(30);
         source.setSize(100, 20);
         source.setLocation(100, 20);
         add(source);

         JButton calcBtn = new JButton("계산");
         calcBtn.setSize(70, 20);
         calcBtn.setLocation(210, 20);
         add(calcBtn);

         JButton resetBtn = new JButton("초기화");
         resetBtn.setSize(70, 20);
         resetBtn.setLocation(210, 50);
         add(resetBtn);

         for(int i=0; i<text.length; i++) {
            la = new JLabel(text[i]);
            la.setHorizontalAlignment(JLabel.RIGHT);
            la.setSize(50, 20);
            la.setLocation(50, 50+i*20);
            add(la);
            tf[i] = new JTextField(30);
            tf[i].setHorizontalAlignment(JTextField.CENTER);
            tf[i].setSize(70, 20);
            tf[i].setLocation(120, 50+i*20);

            add(tf[i]);
         }

         msg = new JLabel("");
         msg.setForeground(Color.RED);
         msg.setSize(260, 20);
         msg.setLocation(20, 225);
         add(msg);

         calcBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               String str = source.getText().trim();
               if(str.length() == 0) {
                  clearResult();
                  msg.setText("금액을 입력하세요.");
                  return;
               }

               int money;
               try {
                  money = Integer.parseInt(str);
               } catch(NumberFormatException ex) {
                  clearResult();
                  msg.setText("숫자만 입력하세요.");
                  return;
               }
               if(money < 0) {
                  clearResult();
                  msg.setText("0 이상의 금액을 입력하세요.");
                  return;
               }

               msg.setText("");
               int res;
               for(int i=0; i<unit.length; i++) {
                  res = money/unit[i];
                  tf[i].setText( Integer.toString(res) );
                  if(res > 0)
                     money = money%unit[i];
               }
            }
         });

         resetBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               source.setText("");
               clearResult();
               msg.setText("");
               source.requestFocus();
            }
         });
      }

      private void clearResult() {
         for(int i=0; i<tf.length; i++)
            tf[i].setText("");
      }
   }

   public static void main(String[] args) {
      new MoneyChangerFrame();
   }
}
