package model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Nguyen Van
 */
public class Student {

    private String id;
    private String name;
    private List<StudentCourse> courses;

    public Student() {
    }

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<StudentCourse> getCourses() {
        return courses;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourses(List<StudentCourse> courses) {
        this.courses = courses;
    }

    @Override
    public String toString() {
        return String.format("%-10s  %-10s", id, name);
    }

    public String toStringDetail() {
        StringBuilder result = new StringBuilder();
        for (StudentCourse course : courses) {
            result.append(String.format("%-10s %-10s", getId(), getName())).
                    append(String.format("%-10s ", course.getSemester())).
                    append("\n");
        }
        return result.toString();

    }

}
