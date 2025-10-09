import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
public class LL {
    public static void main(String[] args) {
        int[][] board = new int[3][3];

         JFrame frame = new JFrame("My Project Window");

        // Set size (width=900, height=900)
        frame.setSize(900, 900);

        // Close program when window is closed
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        

        // Make window visible
        frame.setVisible(true);
         
         JPanel panel = new JPanel()
          {
        
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g;

                // Background
                setBackground(new Color(255, 255, 255));

                // Line style
                g2.setColor(Color.RED);
                g2.setStroke(new BasicStroke(5));

                // Draw lines horizontal
                g2.drawLine(50, 300, 850, 300);
                g2.drawLine(50, 600, 850, 600);

                // Draw lines vertical
                g2.drawLine(300,50,300,850);
                g2.drawLine(600,50,600,850);
               
            }};
                      
                 panel.addMouseListener(new MouseAdapter() {
                 @Override
                 public void mouseClicked(MouseEvent e) {
                       int row = (e.getY()-50)/250;
        int col = (e.getX()-50)/250;
int turn;
        if (row>=0 && row<3 && col>=0 && col<3 && board[row][col]==0) {
            board[row][col] = turn;
            turn = 3-turn; // switch turns
            panel.repaint();
        }
                  
    }

});
   //  Add the panel to the frame
         frame.add(panel);
         }              
        }
    

