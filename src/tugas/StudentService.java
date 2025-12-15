package tugas;

import java.util.*;
import java.io.*;

public class StudentService {

    private final List<Student> data = new ArrayList<>();

    public void createStudent(String npm, String name, double gpa) {
        if (npm == null || npm.isBlank())
            throw new IllegalArgumentException("NPM tidak boleh kosong");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        if (gpa < 0 || gpa > 4)
            throw new IllegalArgumentException("GPA harus 0 - 4");

        if (findByNpm(npm) != null)
            throw new IllegalArgumentException("NPM sudah ada");

        data.add(new Student(npm, name, gpa));
    }

    public List<Student> getAllSorted() {
        data.sort(Comparator.comparing(Student::getNpm));
        return new ArrayList<>(data);
    }

    public Student findByNpm(String npm) {
        return data.stream()
                .filter(s -> s.getNpm().equalsIgnoreCase(npm))
                .findFirst()
                .orElse(null);
    }

    public List<Student> searchByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : data) {
            if (s.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    public boolean updateStudent(String npm, String name, double gpa) {
        Student s = findByNpm(npm);
        if (s == null) return false;

        s.setName(name);
        s.setGpa(gpa);
        return true;
    }

    public boolean deleteStudent(String npm) {
        Student s = findByNpm(npm);
        return s != null && data.remove(s);
    }

    public List<Student> getPage(int page, int size) {
        int from = (page - 1) * size;
        int to = Math.min(from + size, data.size());
        if (from >= data.size() || from < 0) return new ArrayList<>();
        return data.subList(from, to);
    }

    public void exportCsv(String file) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("NPM,NAMA,GPA");
            for (Student s : data) {
                pw.println(s.getNpm() + "," + s.getName() + "," + s.getGpa());
            }
            System.out.println("Export berhasil");
        } catch (IOException e) {
            System.out.println("Gagal export");
        }
    }

    public void importCsv(String file) {
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine(); // skip header
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                createStudent(d[0], d[1], Double.parseDouble(d[2]));
            }
            System.out.println("Import berhasil");
        } catch (Exception e) {
            System.out.println("Gagal import");
        }
    }
}
