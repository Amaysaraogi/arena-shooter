import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** Collects keyboard and mouse state so the game can poll it each frame. */
public class InputHandler extends MouseAdapter implements KeyListener {
    public volatile boolean up;
    public volatile boolean down;
    public volatile boolean left;
    public volatile boolean right;
    public volatile boolean shooting;
    public volatile int mouseX;
    public volatile int mouseY;

    /** One-shot flag: set when Enter is pressed, cleared by whoever consumes it. */
    public volatile boolean enterPressed;

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
                up = true;
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_DOWN:
                down = true;
                break;
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                left = true;
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                right = true;
                break;
            case KeyEvent.VK_ENTER:
                enterPressed = true;
                break;
            default:
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
                up = false;
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_DOWN:
                down = false;
                break;
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                left = false;
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                right = false;
                break;
            default:
                break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // not needed
    }

    /** Clears everything held down, used when the window loses focus. */
    public void reset() {
        up = false;
        down = false;
        left = false;
        right = false;
        shooting = false;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO: start shooting
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO: stop shooting
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        // TODO: track mouse position
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        // TODO: track mouse position while button held
    }
}