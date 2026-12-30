import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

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

        // Aim at the mouse: angle of the vector from the player to the cursor
        aimAngle = Math.atan2(input.mouseY - y, input.mouseX - x);

        // TODO: tick cooldown
    }

    @Override
    public void draw(Graphics2D g) {
        int d = (int) (radius * 2);
        int left = (int) (x - radius);
        int top = (int) (y - radius);

        // Barrel: draw in a rotated coordinate system centered on the player
        AffineTransform saved = g.getTransform();
        g.translate(x, y);
        g.rotate(aimAngle);
        int barrelLength = (int) radius + 14;
        g.setColor(new Color(200, 200, 210));
        g.fillRect(0, -4, barrelLength, 8);
        g.setColor(Color.WHITE);
        g.drawRect(0, -4, barrelLength, 8);
        g.setTransform(saved);   // undo the rotation so nothing else gets rotated

        // Body drawn after the barrel so it covers the barrel's base
        g.setColor(new Color(80, 170, 255));
        g.fillOval(left, top, d, d);
        g.setColor(Color.WHITE);
        g.drawOval(left, top, d, d);
    }

    public void shoot(Game game) {
        // TODO: spawn a Bullet into game if cooldown allows
    }

    public void takeDamage(int amount) {
        // TODO: reduce health, mark dead at 0
    }
}