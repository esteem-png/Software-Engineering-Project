package org.example.coursedashboard.models;

import com.google.cloud.firestore.annotation.DocumentId;

public class Course {

    @DocumentId
    private String courseId;
    private String courseName;
    private String courseCode;
    private String section;
    private String professorId;
    private String semester;
    private String schedule;
    private String room;
    private String descriptionLabel;
    private int maxCapacity;
    private int enrolledCount;

    public Course() {}

    public String getCourseId()          { return courseId; }
    public void setCourseId(String v)    { courseId = v; }

    public String getCourseName()        { return courseName; }
    public void setCourseName(String v)  { courseName = v; }

    public String getCourseCode()        { return courseCode; }
    public void setCourseCode(String v)  { courseCode = v; }

    public String getSection()           { return section; }
    public void setSection(String v)     { section = v; }

    public String getProfessorId()       { return professorId; }
    public void setProfessorId(String v) { professorId = v; }

    public String getSemester()          { return semester; }
    public void setSemester(String v)    { semester = v; }

    public String getSchedule()          { return schedule; }
    public void setSchedule(String v)    { schedule = v; }

    public String getRoom()              { return room; }
    public void setRoom(String v)        { room = v; }

    public int getMaxCapacity()          { return maxCapacity; }
    public void setMaxCapacity(int v)    { maxCapacity = v; }

    public int getEnrolledCount()        { return enrolledCount; }
    public void setEnrolledCount(int v)  { enrolledCount = v; }

    public String getDescriptionLabel() { return descriptionLabel; }
    public void setDescription(String v) { descriptionLabel = v; }

    public int getSpotsRemaining()       { return maxCapacity - enrolledCount; }
}
