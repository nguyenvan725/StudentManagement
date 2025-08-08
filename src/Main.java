
import constants.*;
import controller.StudentController;
import dto.StudentCourseDTO;
import dto.StudentDTO;
import java.util.ArrayList;

import java.util.Scanner;
import util.Validation;

/**
 *
 * @author Nguyen Van
 */
public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        StudentDTO dto = new StudentDTO();
        StudentCourseDTO courseDTO = new StudentCourseDTO();
        StudentController controller = new StudentController();
        System.out.println(Message.MSG_MENU);
        while (true) {
            try {
                String input;
                System.out.print("Enter your choice: ");
                int choice = Validation.checkNumberInLimit(sc.nextLine().trim(), 1, 5);
                switch (choice) {
                    case 1:
                        int count = 3;
                        String id;
                        System.out.println(Message.MSG_TITLE1);

                        while (count > 0) {
                            //nhap id
                            while (true) {
                                try {
                                    System.out.println("ID: ");
                                    id = Validation.checkString(sc.nextLine().trim());
                                    if (controller.findById(id) != null) {
                                        System.err.println("Id has been exist. Try again.");
                                    } else {
                                        dto.setId(id);
                                        break;
                                    }
                                } catch (Exception e) {
                                    System.err.println(e.getMessage());
                                }
                            }

                            //nhap name
                            while (true) {
                                try {
                                    System.out.print("Name: ");
                                    dto.setName(Validation.checkString(sc.nextLine().trim()));
                                    break;
                                } catch (Exception e) {
                                    System.err.println(e.getMessage());
                                }

                            }
                            //nhap semester, course
                            dto.setCourses(new ArrayList<>());
                            while (true) {
                                try {
                                    System.out.println("Course: ");
                                    System.out.println("1. Java");
                                    System.out.println("2. .Net");
                                    System.out.println("3. C/C++");

                                    int choiceCourse = Validation.checkNumberInLimit(sc.nextLine().trim(), 1, 4);
                                    Course course = null;
                                    switch (choiceCourse) {
                                        case 1:
                                            courseDTO.setCourse(Course.JAVA);
                                            //course = Course.JAVA;
                                            break;
                                        case 2:
                                            courseDTO.setCourse(Course.DOT_NET);
                                            //course = Course.DOT_NET;
                                            break;
                                        case 3:
                                            courseDTO.setCourse(Course.DOT_NET);
                                            //course = Course.C_CPP;
                                            break;
                                        case 4:
                                            return;
                                    }
                                    //nhap semester
                                    System.out.println("Semester: ");
                                    String semester = Validation.checkString(sc.nextLine().trim());
                                    courseDTO.setSemester(semester);

                                    break;
                                } catch (Exception e) {
                                    System.err.println(e.getMessage());
                                }
                            }
                            controller.setInputData(dto);
                            controller.setDtoCourse(courseDTO);
                            controller.addStudent();
                            System.out.println("Add successfull");

                            count--;
                            if (count == 0) {
                                System.out.println("Do you want to add more. Y/N");
                                if (Validation.checkYesNo(sc.nextLine().trim())) {
                                    count = 1;
                                } else {
                                    break;
                                }
                            }
                        }
                        break;

                    case 2://find/sort
                       
                        try {
                        System.out.print("Name: ");
                        String name = Validation.checkString(sc.nextLine().trim());
                        if (controller.checkName(name)) {
                            controller.findAndSort(name);
                        } else {
                            System.err.println("Not found");
                        }
                        break;
                    } catch (Exception e) {
                        System.err.println(e.getMessage());
                    }

                    break;
                    case 3://update or delete
                        while (true) {
                            try {
                                System.out.println("ID: ");
                                id = Validation.checkString(sc.nextLine().trim());
                                if (controller.findById(id) == null) {
                                    System.err.println("Not found");
                                } else {
                                    System.out.println("Update/delete: U/D");

                                    //Update
                                    if (Validation.checkUpdateOrDelete(sc.nextLine().trim())) {

                                        //nhap course, semester
                                        dto.setCourses(new ArrayList<>());
                                        String semester;
                                        Course course;
                                        while (true) {
                                            try {
                                                System.out.println("Course: ");
                                                System.out.println("1. Java");
                                                System.out.println("2. .Net");
                                                System.out.println("3. C/C++");

                                                int choiceCourse = Validation.checkNumberInLimit(sc.nextLine().trim(), 1, 4);
                                                course = null;
                                                switch (choiceCourse) {
                                                    case 1:
                                                        course = Course.JAVA;
                                                        break;
                                                    case 2:
                                                        course = Course.DOT_NET;
                                                        break;
                                                    case 3:
                                                        course = Course.C_CPP;
                                                        break;
                                                    case 4:
                                                        return;
                                                }
                                                //nhap semester
                                                System.out.println("Semester: ");
                                                semester = Validation.checkString(sc.nextLine().trim());
                                                controller.setDtoCourse(new StudentCourseDTO(semester, course));
                                                if (controller.updateStudentCourse(id)) {
                                                    System.out.println("Update successfull");
                                                }
                                                break;

                                            } catch (Exception e) {
                                                System.err.println(e.getMessage());
                                            }
                                        }

                                        //delete
                                    } else {
                                        controller.deleteById(id);
                                        System.out.println("Delete succseefull");
                                    }
                                    break;
                                }
                            } catch (Exception e) {
                                System.err.println(e.getMessage());
                            }
                        }
                        break;

                    case 4://report
                        controller.reportInformation();
                        break;
                    case 5:
                        return;
                }
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }

        }
    }
}
