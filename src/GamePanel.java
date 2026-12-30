import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JPanel;

/** Swing panel that runs the game loop and renders the Game. */
public class GamePanel extends JPanel implements Runnable {
    private Thread gameThread;
    private volatile boolean running;
    private volatile int fps;
    private final InputHandler input = new InputHandler();
    private final Game game = new Game(input);

    public GamePanel() {
        setPreferredSize(new Dimension(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT));
        setFocusable(true);
        addKeyListener(input);
        addMouseListener(input);
        addMouseMotionListener(input);
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                input.reset();
            }
        });
    }

    public void start() {
        requestFocusInWindow();
        running = true;
        gameThread = new Thread(this, "game-loop");
        gameThread.start();
    }

    @Override
    public void run() {
        final double dt = 1.0 / Constants.TARGET_FPS;               // seconds per update
        final long nanosPerStep = 1_000_000_000L / Constants.TARGET_FPS;
        final long maxFrameTime = 250_000_000L;                     // cap so a long pause can't cause a flood of updates

        long previous = System.nanoTime();
        long accumulator = 0;
        long fpsTimer = previous;
        int frames = 0;

        while (running) {
            long now = System.nanoTime();
            long frameTime = Math.min(now - previous, maxFrameTime);
            previous = now;
            accumulator += frameTime;

            // Fixed timestep: the game always advances in equal 1/60 s steps
            boolean updated = false;
            while (accumulator >= nanosPerStep) {
                game.update(dt);
                accumulator -= nanosPerStep;
                updated = true;
            }

            if (updated) {
                repaint();
                frames++;
            }

            if (now - fpsTimer >= 1_000_000_000L) {
                fps = frames;
                frames = 0;
                fpsTimer = now;
            }

            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                running = false;
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        game.draw(g2);

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Monospaced", Font.BOLD, 14));
        g2.drawString("FPS: " + fps, 10, 20);
    }
}