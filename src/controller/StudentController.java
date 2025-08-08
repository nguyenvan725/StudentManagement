package controller;

import constants.Course;
import dto.StudentCourseDTO;

import dto.StudentDTO;
import java.util.ArrayList;
import java.util.List;
import model.StudentCourse;
import model.Student;
import services.StudentServices;
import view.StudentView;

/**
 *
 * @author Nguyen Van
 */
public class StudentController {

    private StudentCourseDTO dtoCourse = new StudentCourseDTO();
    private StudentDTO inputData = new StudentDTO();
    private StudentView view = new StudentView();
    private List<Student> listStudent = new ArrayList<>();
    private StudentServices service = new StudentServices();

    //contructor khong tham so
    public StudentController() {
    }

    //setter
    public void setDtoCourse(StudentCourseDTO dtoCourse) {
        this.dtoCourse = dtoCourse;
    }

    public void setInputData(StudentDTO inputData) {
        this.inputData = inputData;
    }

    //add Student
    public void addStudent() {
        Student student = new Student(inputData.getId(), inputData.getName());
        student.getCourses().add(new StudentCourse(dtoCourse.getSemester(), dtoCourse.getCourse()));
        listStudent.add(student);
    }

    //find id to add
    public Student findById(String id) {
        for (Student student : listStudent) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }

    //find name to sort 
    public boolean checkName(String name) {
        for (Student student : listStudent) {
            if (student.getName().contains(name)) {
                return true;
            }
        }
        return false;
    }

    //find name to display
    public void findByName(String name) {
        StringBuilder result = new StringBuilder();
        for (Student student : listStudent) {
            if (student.getName().contains(name)) {
                result.append(student.toStringDetail()).append("\n");
            }
        }
        view.setHeader(String.format("%-10s %-10s %-10s", "Code", "Name", "Semester"));
        view.setBody(result.toString());
        view.report();
    }

    //delete by id
    public void deleteById(String id) {
        listStudent.remove(findById(id));
    }

    //check duplicate
    private boolean isDuplicate(Student student, String semester, Course course) {
        if (student == null || student.getCourses() == null) {
            return false;
        }
        for (StudentCourse sc : student.getCourses()) {
            if (sc.getSemester().equalsIgnoreCase(semester) && sc.getCourse().equals(course)) {
                return true;
            }
        }
        return false;
    }
   

    //checck to update
    public boolean updateStudentCourse(String id) {
        for (Student student : listStudent) {
            if (student.getId().equals(id)) {
                if (isDuplicate(student, dtoCourse.getSemester(), dtoCourse.getCourse())) {
                    return false;
                } else {
                    student.getCourses().add(new StudentCourse(dtoCourse.getSemester(), dtoCourse.getCourse()));
                    return true;
                }
            }
        }
        return false;
    }

    //display information
    public void reportInformation() {
        StringBuilder result = new StringBuilder();
        //duyet tung sinh vien
        for (Student student : listStudent) {
            result.append(String.format("%-10s %-10d", student.toString(), student.getCourses().size())).append("\n");
        }
        view.setHeader(String.format("%-10s %-10s %-10s", "Code", "Name", "Total Courses"));
        view.setBody(result.toString());
        view.report();
    }

    public void findAndSort(String name) {
        service.setListStudent(listStudent);
        service.sortByName();
        listStudent = service.getListStudent();
        findByName(name);
    }


}
