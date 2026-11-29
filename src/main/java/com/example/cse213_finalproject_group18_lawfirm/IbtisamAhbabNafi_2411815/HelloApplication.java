package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        URL fxmlLocation = HelloApplication.class.getResource(
                "/com/example/cse213_finalproject_group18_lawfirm/LoginView.fxml"
        );

        if (fxmlLocation == null) {
            throw new IllegalStateException(
                    "LoginView.fxml was not found!"
            );
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);

        Scene scene = new Scene(loader.load());

        stage.setTitle("Law Firm Portal - Client Login");
        stage.setScene(scene);
        stage.setMinWidth(650);
        stage.setMinHeight(520);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}