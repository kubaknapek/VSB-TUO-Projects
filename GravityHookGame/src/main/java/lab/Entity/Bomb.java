package lab.Entity;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import lab.Collisionable;
import lab.DrawableSimulable;
import lab.GameScene;

public class Bomb extends GameEntity implements DrawableSimulable, Collisionable {

    private Point2D speed;
    private static final double DRAG = 0.9;
    private final Image bombImage = new Image(getClass().getResourceAsStream("/lab/GravityBomb.png"));


    public Bomb(GameScene gameScene, Point2D position, Point2D size) {
        super(gameScene, position, size);
        this.speed = new Point2D(0,0);

    }


    @Override
    protected void drawInternal(GraphicsContext gc) {
        gc.save();
        gc.translate(position.getX(), position.getY());
        gc.scale(1, -1);
        gc.drawImage(bombImage, 0, -size.getY(), size.getX(), size.getY());
        gc.restore();
    }
    public void simulatePhysics(double deltaTime) {
       position = position.add(speed.multiply(deltaTime));
       speed = speed.multiply(DRAG);
    }

    public void addSpeed(Point2D impulse) {
       this.speed = speed.add(impulse);
    }


    public Point2D getCenter() {
        return position.add(size.multiply(0.5));
    }

   public Rectangle2D  getBoundingBox() {
       return new Rectangle2D(position.getX()+ 15, position.getY()+ 15, size.getX() - 20, size.getY()-20);

    }
}
