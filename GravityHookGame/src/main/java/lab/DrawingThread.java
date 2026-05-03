package lab;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import lab.Controllers.GameController;
import lab.Controllers.MenuController;

public class DrawingThread extends AnimationTimer {

    private final Canvas canvas;
    private final GraphicsContext gc;
    private final GameScene gameScene;
    private final GameController gameController;
    private long lastFrame = 0;

    public DrawingThread(Canvas canvas,GameScene gameScene, GameController gameController) {
        this.canvas = canvas;
        this.gc = canvas.getGraphicsContext2D();
        this.gameScene = gameScene;
        this.gameController = gameController;

    }


    @Override
    public void handle(long now) {
        double delta = lastFrame == 0 ? 0 : (now - lastFrame) / 1_000_000_000D;
        lastFrame = now;
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gameScene.draw(gc);
        gameScene.simulatePhysics(delta);
        gameController.updateScoreLabel();
        if (gameScene.GameOver()){
            this.stop();
            gameController.handleGameOver();
        }
    }
}
