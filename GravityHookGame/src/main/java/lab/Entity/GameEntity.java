package lab.Entity;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import lab.DrawableSimulable;
import lab.GameScene;

public  abstract class  GameEntity implements DrawableSimulable {
    protected GameScene gameScene;
    protected Point2D position;
    protected  Point2D size;

    public GameEntity(GameScene gameScene, Point2D position, Point2D size) {
        this.gameScene = gameScene;
        this.position = position;
        this.size = size;
    }

    @Override
    public final void draw(GraphicsContext gc) {
        gc.save();
        drawInternal(gc);
        gc.restore();
    }
    protected abstract void  drawInternal(GraphicsContext gc);

    public Point2D getPosition() {
        return position;
    }
}
