package agh.po.symulatorgui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CarApp extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new
                FXMLLoader(getClass().getResource("car-view.fxml"));
        stage.setTitle("Car simulator");
        stage.setScene(new Scene(loader.load(), 1000, 600));
        stage.show();
    }
    public static void main(String[] args) { launch(args); }
}
