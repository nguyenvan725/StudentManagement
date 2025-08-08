
package services;

import java.util.ArrayList;
import java.util.List;
import model.Student;

/**
 *
 * @author Nguyen Van
 */
public class StudentServices {

    private List<Student> listStudent = new ArrayList<>();

    public StudentServices() {
        
    }

    public List<Student> getListStudent() {
        return listStudent;
    }

    public void setListStudent(List<Student> listStudent) {
        this.listStudent = listStudent;
    }

    public void sortByName() {
        int n = listStudent.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (listStudent.get(j).getName().compareTo(listStudent.get(j + 1).getName()) > 0) {
                    //swap
                    Student tmp = listStudent.get(j);
                    listStudent.set(j, listStudent.get(j + 1));
                    listStudent.set(j + 1, tmp);

                }
            }
        }
    }
}
