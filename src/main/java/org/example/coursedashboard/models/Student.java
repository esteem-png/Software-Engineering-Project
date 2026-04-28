package org.example.coursedashboard.models;

public class Student {

    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private String status;

    public Student() {}

    public String getStudentId()           { return studentId; }
    public void setStudentId(String v)     { studentId = v; }

    public String getFirstName()           { return firstName; }
    public void setFirstName(String v)     { firstName = v; }

    public String getLastName()            { return lastName; }
    public void setLastName(String v)      { lastName = v; }

    public String getEmail()               { return email; }
    public void setEmail(String v)         { email = v; }

    public String getStatus()              { return status; }
    public void setStatus(String v)        { status = v; }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}