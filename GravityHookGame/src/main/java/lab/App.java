package lab;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import lab.Controllers.GameController;
import lab.Controllers.MenuController;
import lab.Controllers.ScoreController;
import java.io.IOException;


public class App extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    private GameController gameController;
    private Stage primaryStage;

    @Override
    public void start(Stage primaryStage) {
        try {

            this.primaryStage = primaryStage;
            primaryStage.resizableProperty();
            switchToMenuScene();
            primaryStage.show();
            primaryStage.setOnCloseRequest(this::exitProgram);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Override
    public void stop() throws Exception {
        gameController.stop();
        super.stop();
    }
    private void exitProgram(WindowEvent evt) {
        System.exit(0);
    }

    public void swithchToGameScene(String playerName) throws IOException {

        FXMLLoader gameLoader = new FXMLLoader(getClass().getResource("/lab/gameWin.fxml"));
        Parent root = gameLoader.load();
        gameController = gameLoader.getController();
        gameController.setApp(this);
        gameController.setPlayerName(playerName);
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        gameController.startGame();
    }

    public void switchToMenuScene() throws IOException {
        FXMLLoader menuLoader = new FXMLLoader(getClass().getResource("/lab/menu.fxml"));
        Parent root = menuLoader.load();
        MenuController menuController = menuLoader.getController();
        menuController.setApp(this);
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
    }
    public void switchToScoreScene(String playerName) throws IOException {

        FXMLLoader scoreLoader = new FXMLLoader(getClass().getResource("/lab/scoreScore.fxml"));
        Parent root = scoreLoader.load();
        ScoreController scoreContoller = scoreLoader.getController();
        scoreContoller.setApp(this);
        scoreContoller.setPlayerName(playerName);
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
    }
}
