package lab.Controllers;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import lab.App;
import lab.DrawingThread;
import lab.GameScene;
import javafx.scene.control.Label;

public class GameController {
    private DrawingThread timer;
    private GameScene gameScene;
    private App app;


    @FXML
    private Label lbScore;


    @FXML
    private Canvas gameCanvas;

    @FXML
    private TextField txtPLayerName;


    @FXML
    void btnToMenu(ActionEvent event) throws IOException {
        app.switchToMenuScene();
    }
    private boolean isGameOverHandled = false;
    private String playerName;
    @FXML
    void initialize() {
        assert gameCanvas != null : "fx:id=\"gameCanvas\" was not injected.";
        assert txtPLayerName != null : "fx:id=\"txtPLayerName\" was not injected.";
        assert lbScore != null : "fx:id=\"lbScore\" was not injected: check your FXML file 'gameWin.fxml'.";


        double w = gameCanvas.getWidth();
        double h = gameCanvas.getHeight();


        if (w <= 0) w = 450;
        if (h <= 0) h = 600;

        gameScene = new GameScene(w, h);

        gameCanvas.setOnMousePressed(event -> handleMouseClick(event));
        gameCanvas.setOnMouseReleased(event -> {
            if (gameScene.getPlayer() != null) {
                gameScene.getPlayer().releaseHook();
            }
        });
    }


    public void stop(){
        timer.stop();
    }

    public  void startGame(){
        this.playerName = txtPLayerName.getText();
        timer = new DrawingThread(gameCanvas, gameScene, this);
        timer.start();
    }
    public void setApp(App app) {
        this.app = app;
    }
    public void setPlayerName(String name) {
        this.txtPLayerName.setText(name);
    }
    private void handleMouseClick(javafx.scene.input.MouseEvent event) {
        double mouseX = event.getX();
        double mouseY = event.getY();
        double gameY = gameCanvas.getHeight() - mouseY;
        gameScene.handleInput(mouseX, gameY);
    }
    public void updateScoreLabel(){
        double score = gameScene.getScore();
        lbScore.setText(String.format("Skóre: %.0f", score));
    }


    public void handleGameOver(){
        if (isGameOverHandled) {
            return;
        }
        isGameOverHandled = true;
        timer.stop();
        double score = gameScene.getScore();
        String playerName = txtPLayerName.getText();
        saveScore(playerName,(int) score);


        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Konec hry");
            alert.setHeaderText("Hra skončila!");
            alert.setContentText("Hráč: " + playerName + "\nVaše skóre: " + (int) score);
            alert.showAndWait();
            try {
                app.swithchToGameScene(playerName);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }
    private void saveScore(String playerName, int score){
        try(BufferedWriter w  = new BufferedWriter(new FileWriter("scores.txt",true))){
        w.write(playerName+","+score);
        w.newLine();
    }catch (IOException e){
            System.out.println(e.getMessage());}
    }


}

