import java.awt.Color;
import java.awt.Graphics2D;

public class Player extends Entity {
    private int health;
    private double shootCooldownTimer;
    private double aimAngle;
    private final InputHandler input;

    public Player(double x, double y, InputHandler input) {
        this.x = x;
        this.y = y;
        this.input = input;
        this.radius = Constants.PLAYER_RADIUS;
        this.health = Constants.PLAYER_MAX_HEALTH;
    }

    @Override
    public void update(double dt) {
        // Read direction from input: -1, 0, or 1 on each axis
        double dx = 0;
        double dy = 0;
        if (input.left) dx -= 1;
        if (input.right) dx += 1;
        if (input.up) dy -= 1;
        if (input.down) dy += 1;

        // Normalize so diagonal movement isn't faster than straight movement
        double length = Math.sqrt(dx * dx + dy * dy);
        if (length > 0) {
            dx /= length;
            dy /= length;
        }

        vx = dx * Constants.PLAYER_SPEED;
        vy = dy * Constants.PLAYER_SPEED;
        x += vx * dt;
        y += vy * dt;

        // Keep the whole circle inside the arena
        x = Math.max(radius, Math.min(Constants.WINDOW_WIDTH - radius, x));
        y = Math.max(radius, Math.min(Constants.WINDOW_HEIGHT - radius, y));

        // TODO: tick cooldown
    }

    @Override
    public void draw(Graphics2D g) {
        int d = (int) (radius * 2);
        int left = (int) (x - radius);
        int top = (int) (y - radius);

        g.setColor(new Color(80, 170, 255));
        g.fillOval(left, top, d, d);
        g.setColor(Color.WHITE);
        g.drawOval(left, top, d, d);
        // TODO: rotate toward aimAngle
    }

    public void shoot(Game game) {
        // TODO: spawn a Bullet into game if cooldown allows
    }

    public void takeDamage(int amount) {
        // TODO: reduce health, mark dead at 0
    }
}