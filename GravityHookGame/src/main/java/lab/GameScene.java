package lab;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import lab.Entity.Bomb;
import lab.Entity.GameEntity;
import lab.Entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameScene {

    private final double width;
    private final double height;
    List<GameEntity> entities = new ArrayList<>();
    private final Player  gravityMan;

    private  int maxScore = 0;
    private static final Random RANDOM = new Random();
    private boolean gameOver = false;
    private double offsetY = 0;
    private double maxHeight = 0;



    public GameScene(double width, double height) {
        this.width = width;
        this.height = height;
        this.gravityMan = new Player(this, new Point2D(width / 2, 50), new Point2D(0, 0));
        entities.add(this.gravityMan);
       generateBombs();
    }

    public void draw(GraphicsContext gc) {
        gc.save();
        gc.setFill(Color.WHITE);
        gc.clearRect(0, 0, gc.getCanvas().getWidth(), gc.getCanvas().getHeight());
        gc.restore();

        gc.save();
        gc.scale(1, -1);
        gc.translate(0, -height);


        gc.setFill(Color.WHITE);
        gc.clearRect(0, 0, width, height);
        gc.translate(0, -offsetY);

        for (GameEntity entity : entities) {
            if (!(entity instanceof Player)) {
                entity.draw(gc);
            }
        }

        if (gravityMan != null) {
            gravityMan.draw(gc);
        }
        gc.restore();
    }
    public void simulatePhysics(double deltaTime) {

        entities.removeIf(e -> e instanceof Bomb && e.getPosition().getY() < offsetY - 100);

        for (GameEntity entity : entities) {
            entity.simulatePhysics(deltaTime);
        }

        double playerHeight = gravityMan.getPosition().getY();
        int currentScore = (int) playerHeight / 10;
        if (currentScore > maxScore) {
            maxScore = currentScore;
        }

        double targetOffsetY = gravityMan.getPosition().getY() - (height / 2);
        if (targetOffsetY > offsetY) {
            offsetY = targetOffsetY;
        }
        if (offsetY + height > maxHeight - 200) {
            generateBombs();
        }

        for (GameEntity entity : entities) {
            if (entity instanceof Bomb bomb) {

                if (gravityMan.getBoundingBox().intersects(bomb.getBoundingBox())) {
                    if (gravityMan.getHookedBomb() == bomb) {
                        System.out.println("BUM! Přitáhl ses až do bomby.");
                        gameOver = true;
                    }
                }
            }
        }
            if (gravityMan.getPosition().getY() < offsetY -100) {
                gameOver = true;
            }
    }

    public double getWidth() {
        return width;
    }
    public Player getPlayer(){
        return gravityMan;
    }

    public boolean GameOver() {
        return gameOver;
    }


    public void handleInput(double x, double y) {
        Point2D clickPoint = new Point2D(x, y+ offsetY);

        Bomb closestBomb = null;
        double minDistance = 100.0;


        for (GameEntity entity : entities) {
            if (entity instanceof Bomb bomb) {
                double distance = clickPoint.distance(bomb.getCenter());


                if (distance < minDistance) {
                    minDistance = distance;
                    closestBomb = bomb;
                }
            }
        }
        if (closestBomb != null) {
            gravityMan.shootHook(closestBomb);
        }
    }
    public void generateBombs(){
       if(maxHeight == 0 ){
           maxHeight = 50;
       }
       double targetHeight = maxHeight + 600;
         while (maxHeight < targetHeight){
             double x = 50 + RANDOM.nextDouble() * (width - 100);
             entities.add(new Bomb(this, new Point2D(x, maxHeight), new Point2D(30,30)));

             if (RANDOM.nextDouble() > 0.6) {
                 double x2 = 50 + RANDOM.nextDouble() * (width - 100);
                 if (Math.abs(x2 - x) > 100) {
                     entities.add(new Bomb(this, new Point2D(x2, maxHeight + RANDOM.nextDouble() * 50), new Point2D(40, 40)));
                 }
             }

             if (RANDOM.nextDouble() > 0.4) {
                 double x3 = 50 + RANDOM.nextDouble() * (width - 100);
                 if (Math.abs(x3 - x) > 80) {
                     entities.add(new Bomb(this, new Point2D(x3, maxHeight + RANDOM.nextDouble() * 40), new Point2D(35, 35)));
                 }
             }
             maxHeight += 80 + RANDOM.nextDouble() * 50;
         }
    }

    public double getScore() {
        return maxScore;
    }

}
