import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

class Student implements Comparable<Student> {
    int studentId;
    String studentName;
    double marks;

    Student(int studentId, String studentName, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {
        return Double.compare(this.marks, other.marks);
    }

    @Override
    public String toString() {
        return "ID: " + studentId + " | Name: " + studentName + " | Marks: " + marks;
    }
}

class StudentRepository<T> {
    private ArrayList<T> records = new ArrayList<>();

    public void add(T item) {
        records.add(item);
    }

    public ArrayList<T> getAll() {
        return records;
    }

    public void displayAll() {
        Iterator<T> iterator = records.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}

public class StudentManagementDemo {
    public static void main(String[] args) {
        StudentRepository<Student> repo = new StudentRepository<>();

        repo.add(new Student(101, "Rohan", 85.5));
        repo.add(new Student(102, "Ananya", 72.0));
        repo.add(new Student(103, "Karthik", 91.0));
        repo.add(new Student(104, "Meera", 68.5));
        repo.add(new Student(105, "Vikram", 80.0));

        System.out.println("1. All Students (via Iterator):");
        repo.displayAll();

        // 2. Sort in ascending order of marks using Comparable
        Collections.sort(repo.getAll());
        System.out.println("\n2. Sorted by Marks (Ascending):");
        repo.displayAll();

        // 3. Sort alphabetically by name using Comparator
        Collections.sort(repo.getAll(), Comparator.comparing(s -> s.studentName));
        System.out.println("\n3. Sorted Alphabetically by Name:");
        repo.displayAll();

        // 4. Randomly rearrange using Collections.shuffle()
        Collections.shuffle(repo.getAll());
        System.out.println("\n4. Shuffled Student Records:");
        repo.displayAll();

        // 5. Java Stream API: Filter students >= 80 marks and extract names
        System.out.println("\n5. Students scoring 80 or above:");
        List<Student> topStudents = repo.getAll().stream()
                .filter(s -> s.marks >= 80)
                .collect(Collectors.toList());
        topStudents.forEach(System.out::println);

        List<String> topNames = topStudents.stream()
                .map(s -> s.studentName)
                .collect(Collectors.toList());
        System.out.println("Names of students scoring 80 or above: " + topNames);
    }
}
