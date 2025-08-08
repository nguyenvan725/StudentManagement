package constants;

/**
 *
 * @author Nguyen Van
 */
public class Message {

    private Message() {
    }

    public static final String MSG_MENU = "WELCOME TO STUDENT MANAGEMENT\n"
            + "1.	Create\n"
            + "2.	Find and Sort\n"
            + "3.	Update/Delete\n"
            + "4.	Add course\n"
            + "5.	Exit";
    public static final String MSG_TITLE1 = "-----------Create----------";
    public static final String MSG_TITLE2 = "-----------Find and Sort----------";
    public static final String MSG_TITLE3 = "-----------Update/Delete----------";
    public static final String MSG_TITLE5 = "-----------Report----------";
    public static final String MSG_RANGE_1_5 = "Number must be a potitive integer in range of 1 to 5. Try again.";
    public static final String MSG_NUMBER = "Input must be a positive integer number. Try again.";
    public static final String MSG_STRING = "Input cannot null, empty. Input must be a string. Try again.";
    public static final String MSG_YN = "Please enter Y/N.";
    public static final String MSG_UD = "Please enter U/D.";
    public static final String MSG_USER_NAME_EXIST = "User name has been exist. Try again.";
    public static final String MSG_USER_NAME_NOT_EXIST = "User name is not exist. Try again.";
    public static final String MSG_PASSWORD = "Incorrect password. Try again.";

}
