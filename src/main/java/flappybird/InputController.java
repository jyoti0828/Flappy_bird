package flappybird;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** Maps keyboard and mouse input to game actions. */
public class InputController {
    InputController(GamePanel panel) {
        panel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_SPACE -> panel.primaryAction();
                    case KeyEvent.VK_P -> panel.togglePause();
                    case KeyEvent.VK_L -> panel.toggleOrientation();
                    case KeyEvent.VK_A -> panel.toggleAutopilot();
                    default -> { }
                }
            }
        });
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                panel.primaryAction();
            }
        });
    }
}
