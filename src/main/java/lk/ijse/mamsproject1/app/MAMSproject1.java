package lk.ijse.mamsproject1.app;

import javafx.application.Application;
import javafx.stage.Stage;

public class MAMSproject1 extends Application {

    @Override
    public void start(Stage stage) {
        Navigator.init(stage);
        stage.setTitle("MAMS - Appointment Management System");
        stage.setMinWidth(900);
        stage.setMinHeight(600);
        stage.setResizable(true);
        Navigator.goTo("Login.fxml");
        stage.setMaximized(true); // full-size by default; the user can still restore or resize
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}