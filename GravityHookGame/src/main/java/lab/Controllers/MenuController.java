package lab.Controllers;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import lab.App;

public class MenuController {
    private App app;

    @FXML
    private AnchorPane Panel;

    @FXML
    private TextField PlayerName;

    @FXML
    private Canvas gameCanvas;

    @FXML
    void PlayerName(ActionEvent event) {
    }

    @FXML
    void btnPlay(ActionEvent event) throws IOException {
        String name = PlayerName.getText();
        String errorMessage = "Player name is empty";
        if (name.isEmpty() || name.equals(errorMessage)) {
            PlayerName.setText(errorMessage);

        } else {
            app.swithchToGameScene(name);
        }
    }

    @FXML
    void btnQuit(ActionEvent event) {
        System.exit(0);
    }

    @FXML
    void btnScore(ActionEvent event) throws IOException {
        String name = PlayerName.getText();
        String errorMessage = "Player name is empty";
        if (name.isEmpty() || name.equals(errorMessage)) {
            PlayerName.setText(errorMessage);

        } else {
            app.switchToScoreScene(name);
        }
    }

    @FXML
    void initialize() {
        assert Panel != null : "fx:id=\"Panel\" was not injected: check your FXML file 'menu.fxml'.";
        assert PlayerName != null : "fx:id=\"PlayerName\" was not injected: check your FXML file 'menu.fxml'.";
        assert gameCanvas != null : "fx:id=\"gameCanvas\" was not injected: check your FXML file 'menu.fxml'.";

    }
    public  void setApp(App app) {
        this.app = app;
    }


}
