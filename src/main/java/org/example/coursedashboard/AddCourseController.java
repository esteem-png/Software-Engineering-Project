package org.example.coursedashboard;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.cloud.FirestoreClient;
import org.example.coursedashboard.models.Course;
import org.example.coursedashboard.util.SceneNavigator;

public class AddCourseController {

    @FXML private TextField courseNameField;
    @FXML private TextField courseCodeField;
    @FXML private TextField sectionField;
    @FXML private TextField scheduleField;
    @FXML private TextField roomField;
    @FXML private TextField semesterField;
    @FXML private TextField capacityField;
    @FXML private TextArea descriptionField;

    @FXML private Button cancelButton;

    private final Firestore db = FirestoreClient.getFirestore();

    @FXML
    private void handleSave() {

        Course course = new Course();

        course.setCourseName(courseNameField.getText());
        course.setCourseCode(courseCodeField.getText());
        course.setSection(sectionField.getText());
        course.setSchedule(scheduleField.getText());
        course.setRoom(roomField.getText());
        course.setSemester(semesterField.getText());
        course.setDescription(descriptionField.getText());

        course.setMaxCapacity(Integer.parseInt(capacityField.getText()));
        course.setEnrolledCount(0);

        db.collection("courses")
                .add(course)
                .addListener(() -> System.out.println("Saved!"), Runnable::run);
    }

    @FXML
    private void handleCancel() {

        Stage stage = (Stage) cancelButton.getScene().getWindow();

        SceneNavigator.switchScene(
                stage,
                "/org/example/coursedashboard/CourseView.fxml"
        );
    }
}