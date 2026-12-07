import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Service {
    // Commit5_1.1
    private static final String FILE_NAME = "db.txt";

    public Service() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    public void addStudent(Student student) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(student.toFileString());
            writer.newLine();
        }
    }

    public List<Student> getStudents() throws IOException {
        List<Student> students = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Student student = Student.fromFileString(line);
                    if (student != null) {
                        students.add(student);
                    }
                }
            }
        }
        return students;
    }

    private void saveAll(List<Student> students) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, false))) {
            for (Student student : students) {
                writer.write(student.toFileString());
                writer.newLine();
            }
        }
    }

    // Commit5_1.2
    public List<Student> findStudentByName(String imie) throws IOException {
        List<Student> result = new ArrayList<>();
        for (Student s : getStudents()) {
            if (s.getImie().equalsIgnoreCase(imie)) {
                result.add(s);
            }
        }
        return result;
    }

    // Commit5_1.3
    public boolean deleteStudent(String imie, String nazwisko) throws IOException {
        List<Student> students = getStudents();
        boolean removed = students.removeIf(s ->
                s.getImie().equalsIgnoreCase(imie) && s.getNazwisko().equalsIgnoreCase(nazwisko));
        if (removed) {
            saveAll(students);
        }
        return removed;
    }
}