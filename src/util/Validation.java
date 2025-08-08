package util;

import constants.Message;
import exception.SystemException;

/**
 *
 * @author Nguyen Van
 */
public class Validation {

    private Validation() {
    }

    public static int checkNumberInLimit(String input, int min, int max) throws SystemException {
        while (true) {
            try {
                int result = Integer.parseInt(input.trim());
                if (result < min || result > max) {
                    throw new SystemException(Message.MSG_RANGE_1_5);
                } else {
                    return result;
                }
            } catch (NumberFormatException e) {
                throw new SystemException(Message.MSG_NUMBER);

            }
        }

    }

    public static String checkString(String input) throws SystemException {
        while (true) {
            if (input.isEmpty()) {
                throw new SystemException(Message.MSG_STRING);
            }
            return input;
        }

    }

//kiem tra choice yes no
    public static boolean checkYesNo(String input) throws SystemException {
        while (true) {
            if (input.isEmpty()) {
                throw new SystemException(Message.MSG_STRING);
            } else {
                if (input.equalsIgnoreCase("y")) {
                    return true;
                } else if (input.equalsIgnoreCase("n")) {
                    return false;
                } else {
                    throw new SystemException(Message.MSG_YN);
                }
            }
        }

    }

    public static boolean checkUpdateOrDelete(String input) throws SystemException {
        while (true) {
            if (input.isEmpty()) {
                throw new SystemException(Message.MSG_STRING);
            } else {
                if (input.equalsIgnoreCase("U")) {
                    return true;
                } else if (input.equalsIgnoreCase("D")) {
                    return false;
                } else {
                    throw new SystemException(Message.MSG_UD);
                }
            }
        }

    }
}
