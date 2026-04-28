package org.example.coursedashboard;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import org.example.coursedashboard.models.Course;
import org.example.coursedashboard.services.CourseService;

public class CourseController {

    @FXML private Label courseNameLabel;
    @FXML private Label courseCodeLabel;
    @FXML private Label scheduleLabel;
    @FXML private Label roomLabel;
    @FXML private Label semesterLabel;
    @FXML private Label statusLabel;
    @FXML private Label capacityLabel;
    @FXML private Label descriptionLabel;

    private final CourseService courseService = new CourseService();

    @FXML
    public void initialize() {

    }

    public void initData(String courseId) {
        loadCourse(courseId);
    }

    public void loadCourse(String courseId) {

        courseService.getCourseById(courseId, course -> {

            if (course == null) {
                courseNameLabel.setText("Course not found");
                return;
            }

            courseNameLabel.setText(
                    course.getCourseName() != null ? course.getCourseName() : "N/A"
            );

            courseCodeLabel.setText(
                    (course.getCourseCode() != null ? course.getCourseCode() : "N/A")
                            + " - Section "
                            + (course.getSection() != null ? course.getSection() : "N/A")
            );

            scheduleLabel.setText(
                    "Schedule: " + (course.getSchedule() != null ? course.getSchedule() : "N/A")
            );

            roomLabel.setText(
                    "Room: " + (course.getRoom() != null ? course.getRoom() : "N/A")
            );

            semesterLabel.setText(
                    "Semester: " + (course.getSemester() != null ? course.getSemester() : "N/A")
            );

            statusLabel.setText(
                    "Status: " + courseService.getCourseStatus(course)
            );

            capacityLabel.setText(
                    "Capacity: " + course.getEnrolledCount() + "/" + course.getMaxCapacity()
            );

            descriptionLabel.setText(course.getDescriptionLabel());

        });
    }}