package lab.Controllers;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import lab.App;
import lab.Entity.Score;
import java.util.List;
import javafx.scene.control.TableView;
public class ScoreController {
    private App app;

    @FXML
    private ResourceBundle resources;

    @FXML
    private TableColumn<Score, String> c1Table;

    @FXML
    private TableColumn<Score, Integer> c2Table;

    @FXML
    private TableView<Score> idTable;


    @FXML
    void btnExit(ActionEvent event) {
        System.exit(0);
    }

    private String savedName;

    public void setPlayerName(String name) {
        this.savedName = name;
    }
    @FXML
    void btnMenu(ActionEvent event) throws IOException {
        app.switchToMenuScene();
    }

    @FXML
    void btnPlay(ActionEvent event) throws IOException {

        app.swithchToGameScene(savedName);
    }

    @FXML
    void initialize() {
        assert c1Table != null : "fx:id=\"c1Table\" was not injected: check your FXML file 'scoreWin.fxml'.";
        assert c2Table != null : "fx:id=\"c2Table\" was not injected: check your FXML file 'scoreWin.fxml'.";
        assert idTable != null : "fx:id=\"idTable\" was not injected: check your FXML file 'scoreWin.fxml'.";
        c1Table.setCellValueFactory(new PropertyValueFactory<>("name"));
        c2Table.setCellValueFactory(new PropertyValueFactory<>("score"));
        loadScores();
    }
    public void setApp(App app) {
        this.app = app;
    }
    private void loadScores() {
        List<Score> scores = new ArrayList<>();
        try (BufferedReader r = new BufferedReader(new FileReader("scores.txt"))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    String playerName = parts[0];
                    int scoreValue = Integer.parseInt(parts[1]);
                    scores.add(new Score(playerName, scoreValue));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();

        }
        ObservableList<Score> observableList = FXCollections.observableList(scores);
        idTable.setItems(observableList);


    }

}
