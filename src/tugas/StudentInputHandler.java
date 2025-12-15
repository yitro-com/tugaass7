package tugas;

public class StudentInputHandler {

    private int invalidAttempts = 0;
    private static final int MAX_ATTEMPTS = 3;

    public Student process(String npm, String name, double gpa)
            throws InvalidInputException, TooManyInvalidAttemptsException {

        if (invalidAttempts >= MAX_ATTEMPTS) {
            throw new TooManyInvalidAttemptsException();
        }

        if (npm == null || npm.isBlank()
                || name == null || name.isBlank()
                || gpa < 0 || gpa > 4) {

            invalidAttempts++;
            throw new InvalidInputException("Input tidak valid");
        }

        invalidAttempts = 0;
        return new Student(npm, name, gpa);
    }
}
