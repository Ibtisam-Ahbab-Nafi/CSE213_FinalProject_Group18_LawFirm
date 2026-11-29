package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {

        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("Client-view.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load());

        // Get the dashboard controller
        ClientDashboardController controller =
                fxmlLoader.getController();

        // Create a temporary Client for testing
        Client testClient = new Client(
                101,
                "John Doe",
                "john@gmail.com",
                "01712345678",
                "Dhaka, Bangladesh"
        );

        // Send Client information to the dashboard
        controller.setClient(testClient);

        stage.setTitle("Law Firm Portal - Client Dashboard");
        stage.setScene(scene);
        stage.show();
    }

}
