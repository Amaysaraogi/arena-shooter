import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.util.ArrayList;
import java.util.List;

/** Owns the game world and the state machine. No Swing window code lives here. */
public class Game {
    private GameState state = GameState.TITLE;
    private Player player;
    private final List<Enemy> enemies = new ArrayList<>();
    private final List<Bullet> bullets = new ArrayList<>();
    private final InputHandler input;
    private int score;
    private int wave;
    private double spawnTimer;

    public Game(InputHandler input) {
        this.input = input;
    }

    public void startNewGame() {
        player = new Player(Constants.WINDOW_WIDTH / 2.0, Constants.WINDOW_HEIGHT / 2.0, input);
        enemies.clear();
        bullets.clear();
        score = 0;
        wave = 1;
        spawnTimer = 0;
        state = GameState.PLAYING;
    }

    public void update(double dt) {
        switch (state) {
            case TITLE:
                if (input.enterPressed) {
                    input.enterPressed = false;
                    startNewGame();
                }
                break;
            case PLAYING:
                player.update(dt);
                // TODO: spawn, collide, cleanup
                break;
            case PAUSED:
                break;
            case GAME_OVER:
                break;
        }
    }

    public void draw(Graphics2D g) {
        // Arena background
        g.setColor(new Color(30, 30, 36));
        g.fillRect(0, 0, Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);

        switch (state) {
            case TITLE:
                drawCenteredText(g, "ARENA SURVIVAL SHOOTER", 40, Constants.WINDOW_HEIGHT / 2);
                drawCenteredText(g, "Press ENTER to start", 20, Constants.WINDOW_HEIGHT / 2 + 40);
                break;
            case PLAYING:
                player.draw(g);
                // TODO: draw other entities and HUD
                break;
            case PAUSED:
                break;
            case GAME_OVER:
                break;
        }
    }

    public void addBullet(Bullet bullet) {
        // TODO: add to bullets list
    }

    private void spawnEnemies(double dt) {
        // TODO: spawn enemies at arena edges based on timer and wave
    }

    private void checkCollisions() {
        // TODO: bullet vs enemy, enemy vs player (circle-circle)
    }

    private void removeDeadEntities() {
        // TODO: remove entities where alive == false
    }

    private void drawHud(Graphics2D g) {
        // TODO: health, score, wave
    }

    private void drawCenteredText(Graphics2D g, String text, int size, int centerY) {
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, size));
        FontMetrics fm = g.getFontMetrics();
        int x = (Constants.WINDOW_WIDTH - fm.stringWidth(text)) / 2;
        g.drawString(text, x, centerY);
    }
}