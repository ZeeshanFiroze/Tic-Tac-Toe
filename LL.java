import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
public class LL {
    public static void main(String[] args) {
        int[][] board = new int[3][3];

         JFrame frame = new JFrame("My Project Window");

        frame.setSize(900, 900);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        

        frame.setVisible(true);
         
         JPanel panel = new JPanel()
          {
        
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                
                setBackground(new Color(255, 255, 255));

                
                g2.setColor(Color.RED);
                g2.setStroke(new BasicStroke(5));

                //  horizontal
                g2.drawLine(50, 300, 850, 300);
                g2.drawLine(50, 600, 850, 600);

                //  vertical
                g2.drawLine(300,50,300,850);
                g2.drawLine(600,50,600,850);
               
            }};
                      
                 panel.addMouseListener(new MouseAdapter() {
                 @Override
                 public void mouseClicked(MouseEvent e) {
                       int row = (e.getY()-50)/250;
        int col = (e.getX()-50)/250;
           final int[] turn = {1};
        if (row>=0 && row<3 && col>=0 && col<3 && board[row][col]==0) {
            board[row][col] = turn[0];
            turn[0] = 3-turn[0]; // switch turns
            panel.repaint();
        }
                  
    }

});
   //  Add the panel to the frame
         frame.add(panel);
         frame.setVisible(true);
         public void drawx(Graphics g, int row, int col, int player) {
            Graphics2D g2 = (Graphics2D) g;
            int x = 50 + col * 250;
            int y = 50 + row * 250;

            if (player == 1) {
                g2.setColor(Color.BLUE);
                g2.setStroke(new BasicStroke(10));
                g2.drawLine(x + 50, y + 50, x + 200, y + 200);
                g2.drawLine(x + 200, y + 50, x + 50, y + 200);
            } else if (player == 2) {
                g2.setColor(Color.GREEN);
                g2.setStroke(new BasicStroke(10));
                g2.drawOval(x + 50, y + 50, 150, 150);
            }
         }              
        }
    }

    

