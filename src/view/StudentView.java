package view;

/**
 *
 * @author Nguyen Van
 */
public class StudentView {

    private String header;
    private String body;

    public StudentView() {
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public void report() {
        System.out.println(header);
        System.out.println(body);

    }
}
