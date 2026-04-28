package org.example.coursedashboard.services;

import com.google.cloud.firestore.*;
import com.google.firebase.cloud.FirestoreClient;
import org.example.coursedashboard.models.Course;

import javafx.application.Platform;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class CourseService {

    private final Firestore db;

    public CourseService() {
        this.db = FirestoreClient.getFirestore();
    }

    // -------------------------------
    // GET ONE COURSE (async)
    // -------------------------------
    public void getCourseById(String courseId, Consumer<Course> callback) {

        new Thread(() -> {
            try {

                DocumentSnapshot doc = db.collection("courses")
                        .document(courseId)
                        .get()
                        .get();

                Course course = doc.exists()
                        ? doc.toObject(Course.class)
                        : null;

                Platform.runLater(() -> callback.accept(course));

            } catch (Exception e) {
                System.out.println("FIREBASE ERROR: " + e.getMessage());

                Platform.runLater(() -> callback.accept(null));
            }
        }).start();
    }

    // -------------------------------
    // GET ALL COURSES (for list view)
    // -------------------------------
    public void getAllCourses(Consumer<List<Course>> callback) {

        new Thread(() -> {
            try {

                QuerySnapshot snapshot = db.collection("courses")
                        .get()
                        .get();

                List<Course> courses = new ArrayList<>();

                for (DocumentSnapshot doc : snapshot.getDocuments()) {
                    Course course = doc.toObject(Course.class);
                    courses.add(course);
                }

                Platform.runLater(() -> callback.accept(courses));

            } catch (Exception e) {
                e.printStackTrace();
                Platform.runLater(() -> callback.accept(new ArrayList<>()));
            }
        }).start();
    }

    // -------------------------------
    // COURSE STATUS
    // -------------------------------
    public String getCourseStatus(Course course) {

        String semester = course.getSemester();
        if (semester == null) return "Unknown";

        String lower = semester.toLowerCase();

        int currentYear = java.time.Year.now().getValue();
        int currentMonth = java.time.LocalDate.now().getMonthValue();

        int semesterYear;

        try {
            semesterYear = Integer.parseInt(semester.split(" ")[1]);
        } catch (Exception e) {
            return "Unknown";
        }

        if (semesterYear > currentYear) return "Upcoming";
        if (semesterYear < currentYear) return "Archived";

        if (lower.contains("spring") && currentMonth <= 5) return "Active";
        if (lower.contains("summer") && currentMonth <= 8) return "Active";
        if (lower.contains("fall") && currentMonth >= 9) return "Active";

        return "Archived";
    }
}
