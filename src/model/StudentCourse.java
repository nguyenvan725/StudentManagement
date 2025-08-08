
package model;

import constants.Course;

/**
 *
 * @author Nguyen Van
 */
public class StudentCourse {
    private String semester;
    private Course course;

    public StudentCourse() {
    }

    public StudentCourse(String semester, Course course) {
        this.semester = semester;
        this.course = course;
    }

    public String getSemester() {
        return semester;
    }

    public Course getCourse() {
        return course;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
    
}
