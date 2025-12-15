package tugas;

public class TooManyInvalidAttemptsException extends Exception {
    public TooManyInvalidAttemptsException() {
        super("Terlalu banyak input salah");
    }
}
