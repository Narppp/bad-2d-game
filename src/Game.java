
import java.awt.*;
import javax.swing.*;

public class Game {
        public static void main(String[] args) {
                SwingUtilities.invokeLater(() -> {
                        // Frame
                        JFrame frame = new JFrame();

                        frame.setTitle("Bad 2d Game");
                        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                        frame.setResizable(false);
                        frame.setSize(1000,600);

                        // Random shi
                        frame.getContentPane().setBackground(new Color(0,0,0));
                        frame.setVisible(true);
                });
        }
}
