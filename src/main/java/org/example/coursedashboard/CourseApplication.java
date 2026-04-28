package org.example.coursedashboard;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.coursedashboard.services.FirebaseConfig;

import java.net.URL;

public class CourseApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FirebaseConfig.initialize();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/NewCourseAdder.fxml")
        );

        Scene scene = new Scene(loader.load(), 1000, 800);

        stage.setTitle("Course Dashboard");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}