package com.example.cse213_finalproject_group18_lawfirm.IbtisamAhbabNafi_2411815.Administrator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AdministratorDashboardTest extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/example/cse213_finalproject_group18_lawfirm/Administrator-view.fxml")
        );

        Scene scene = new Scene(loader.load());

        AdministratorDashboardController controller = loader.getController();

        Administrator administrator = new Administrator(
                1001,
                "System Administrator",
                "admin@lawfirm.com"
        );

        controller.setAdministrator(administrator);

        stage.setTitle("Law Firm Management System - Administrator");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}