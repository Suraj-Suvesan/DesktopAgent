import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Body extends JWindow{

    private JLabel avatarLabel;
    private Point mouseOffset;

    public Body()
    {
        setAlwaysOnTop(true);
        setBackground(new Color(0,0,0,0));

        ImageIcon avatar = new ImageIcon("Resources/smiley.png");
        avatarLabel = new JLabel(avatar);
        add(avatarLabel);

        avatarLabel.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                mouseOffset = e.getPoint();
            }
        });

        avatarLabel.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                setLocation(e.getXOnScreen() - mouseOffset.x, e.getYOnScreen() - mouseOffset.y);
            }
        });

        pack();
        setLocationRelativeTo(null); // center screen
        setVisible(true);

    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(Body::new);
    }
}
