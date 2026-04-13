package test.example.model;

import javafx.beans.property.*;

public class Student {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty firstName = new SimpleStringProperty();
    private final StringProperty lastName = new SimpleStringProperty();
    private final IntegerProperty age = new SimpleIntegerProperty();
    private final StringProperty email = new SimpleStringProperty();
    private final StringProperty major = new SimpleStringProperty();
    private final DoubleProperty gpa = new SimpleDoubleProperty();
    private final StringProperty enrollmentYear = new SimpleStringProperty();

    public Student(
          int id,
          String firstName,
          String lastName,
          int age,
          String email,
          String major,
          double gpa,
          String enrollmentYear) {
        this.id.set(id);
        this.firstName.set(firstName);
        this.lastName.set(lastName);
        this.age.set(age);
        this.email.set(email);
        this.major.set(major);
        this.gpa.set(gpa);
        this.enrollmentYear.set(enrollmentYear);
    }

    public int getId() { return id.get(); }
    public IntegerProperty idProperty() { return id; }

    public String getFirstName() { return firstName.get(); }
    public StringProperty firstNameProperty() { return firstName; }
    public void setFirstName(String v) { firstName.set(v); }

    public String getLastName() { return lastName.get(); }
    public StringProperty lastNameProperty() { return lastName; }
    public void setLastName(String v) { lastName.set(v); }

    public int getAge() { return age.get(); }
    public IntegerProperty ageProperty() { return age; }
    public void setAge(int v) { age.set(v); }

    public String getEmail() { return email.get(); }
    public StringProperty emailProperty() { return email; }
    public void setEmail(String v) { email.set(v); }

    public String getMajor() { return major.get(); }
    public StringProperty majorProperty() { return major; }
    public void setMajor(String v) { major.set(v); }

    public double getGpa() { return gpa.get(); }
    public DoubleProperty gpaProperty() { return gpa; }
    public void setGpa(double v) { gpa.set(v); }

    public String getEnrollmentYear() { return enrollmentYear.get(); }
    public StringProperty enrollmentYearProperty() { return enrollmentYear; }
    public void setEnrollmentYear(String v) { enrollmentYear.set(v); }
}