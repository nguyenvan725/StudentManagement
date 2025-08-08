package dto;

import java.util.List;
import model.StudentCourse;

/**
 *
 * @author Nguyen Van
 */
public class StudentDTO {

    private String id;
    private String name;
    private List<StudentCourseDTO> courses;

    public StudentDTO() {
        
    }

    public StudentDTO(String id, String name, List<StudentCourseDTO> courses) {
        this.id = id;
        this.name = name;
        this.courses = courses;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<StudentCourseDTO> getCourses() {
        return courses;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCourses(List<StudentCourseDTO> courses) {
        this.courses = courses;
    }

    

}
