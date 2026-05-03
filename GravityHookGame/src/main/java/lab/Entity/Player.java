package lab.Entity;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import lab.Collisionable;
import lab.DrawableSimulable;
import lab.GameScene;

public class Player extends GameEntity implements DrawableSimulable, Collisionable {

    private  Point2D velocity;
    private final Point2D acceleration;
    private final Image playerImage = new Image(getClass().getResourceAsStream("/lab/GravityPlayer.png"));
    private Bomb hookedBomb = null;
    private static final double GRAVITY = -200;
    private static final double PULL_STRENGTH = 230;

    public Player(GameScene gameScene, Point2D position, Point2D velocity) {
        super(gameScene, position, new Point2D(20, 20));
        this.velocity = velocity;
        this.acceleration = new Point2D(0, GRAVITY);
    }

    @Override
    protected void drawInternal(GraphicsContext gc) {

        if (hookedBomb != null) {
            gc.setStroke(Color.YELLOW);
            gc.setLineWidth(2);
            Point2D myCenter = getCenter();
            Point2D bombCenter = hookedBomb.getCenter();
            gc.strokeLine(myCenter.getX(), myCenter.getY(), bombCenter.getX(), bombCenter.getY());
        }

        gc.translate(position.getX(), position.getY());
        gc.scale(1, -1);

            gc.drawImage(playerImage, 0, -size.getY(), size.getX(), size.getY());

        gc.restore();

    }

    @Override
    public void simulatePhysics(double deltaTime) {
        velocity = velocity.multiply(0.995);
        velocity = velocity.add(acceleration.multiply(deltaTime));
        position = position.add(velocity.multiply(deltaTime));


        if (position.getY() < 0) {
            position = new Point2D(position.getX(), 0);
            velocity = new Point2D(velocity.getX(), -velocity.getY() * 0.5);
        }
        if (position.getX() < 0) {
            position = new Point2D(0, position.getY());
            velocity = new Point2D(-velocity.getX() * 0.5, velocity.getY());
        }
        double sceneWidth = gameScene.getWidth();
        if (position.getX() > sceneWidth - size.getX()) {
            position = new Point2D(sceneWidth - size.getX(), position.getY());
            velocity = new Point2D(-velocity.getX() * 0.5, velocity.getY());
        }



        if (hookedBomb != null) {
            pullBomb(deltaTime);
            Point2D vectorToBomb = hookedBomb.getCenter().subtract(this.getCenter());
            double distanceToBomb = vectorToBomb.magnitude();
            Point2D directionToBomb = vectorToBomb.normalize();
            double pullStrength = 150.0 / Math.max(distanceToBomb, 1.0);
            if (pullStrength > 3.0) {
                pullStrength = 3.0;
            }
            Point2D pullForce = directionToBomb.multiply(PULL_STRENGTH * pullStrength);
            velocity = velocity.add(pullForce.multiply(deltaTime));
        }
        position = position.add(velocity.multiply(deltaTime));
    }

    private void pullBomb(double deltaTime) {
        Point2D myCenter = getCenter();
        Point2D bombCenter = hookedBomb.getCenter();

        Point2D directionToBomb = bombCenter.subtract(myCenter);

        Point2D dirNormalized = directionToBomb.normalize();

        Point2D forceOnPlayer = dirNormalized.multiply(PULL_STRENGTH * deltaTime);
        this.velocity = this.velocity.add(forceOnPlayer);
        double bombHeaviness = 0.3;
        Point2D forceOnBomb = dirNormalized.multiply(-PULL_STRENGTH * bombHeaviness * deltaTime);
        hookedBomb.addSpeed(forceOnBomb);
    }

    public void shootHook(Bomb bomb) {
        this.hookedBomb = bomb;
    }

    public void releaseHook() {
        this.hookedBomb = null;
    }

    public Bomb getHookedBomb() {
        return hookedBomb;
    }
    public Rectangle2D getBoundingBox() {
        return new Rectangle2D(position.getX(), position.getY(), size.getX(), size.getY());
    }

    public Point2D getCenter() {
        return position.add(size.multiply(0.5));
    }
}
