package tugas;

public class MainApp {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        new StudentControllerGUI(service);
    }
}
