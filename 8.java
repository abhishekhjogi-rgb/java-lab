import java.util.*;
import java.util.stream.Collectors;

// User-defined Student class
class Student implements Comparable<Student> {
    private int id;
    private String name;
    private double marks;

    public Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public double getMarks() {
        return marks;
    }

    public String getName() {
        return name;
    }

    // Comparable: Sort by marks
    @Override
    public int compareTo(Student s) {
        return Double.compare(this.marks, s.marks);
    }

    @Override
    public String toString() {
        return "ID: " + id +
               ", Name: " + name +
               ", Marks: " + marks;
    }
}

// Generic class
class StudentManager<T> {
    private ArrayList<T> students = new ArrayList<>();

    public void addStudent(T student) {
        students.add(student);
    }

    public ArrayList<T> getStudents() {
        return students;
    }
}

public class StudentManagement {
    public static void main(String[] args) {
        // Generic class storing Student objects
        StudentManager<Student> manager = new StudentManager<>();

        manager.addStudent(new Student(101, "Anu", 85));
        manager.addStudent(new Student(102, "Rahul", 72));
        manager.addStudent(new Student(103, "Priya", 91));
        manager.addStudent(new Student(104, "Kiran", 65));
        manager.addStudent(new Student(105, "Sneha", 88));

        // 1. Display using Iterator
        System.out.println("----- Student Details -----");
        Iterator<Student> iterator = manager.getStudents().iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 2. Sort using Comparable
        System.out.println("\n----- Sorted by Marks -----");
        Collections.sort(manager.getStudents());
        for (Student s : manager.getStudents()) {
            System.out.println(s);
        }

        // 3. Sort using Comparator
        System.out.println("\n----- Sorted by Name -----");
        Comparator<Student> nameComparator = Comparator.comparing(Student::getName);
        Collections.sort(manager.getStudents(), nameComparator);
        for (Student s : manager.getStudents()) {
            System.out.println(s);
        }

        // 4. Shuffle using Collections
        System.out.println("\n----- Shuffled Student List -----");
        Collections.shuffle(manager.getStudents());
        for (Student s : manager.getStudents()) {
            System.out.println(s);
        }

        // 5. Stream API - filter()
        System.out.println("\n----- Students Scoring 80 or Above -----");
        List<Student> toppers = manager.getStudents()
                .stream()
                .filter(s -> s.getMarks() >= 80)
                .collect(Collectors.toList());
        for (Student s : toppers) {
            System.out.println(s);
        }

        // 6. Stream API - map() and collect()
        System.out.println("\n----- Names of Students Scoring 80 or Above -----");
        List<String> names = toppers.stream()
                .map(Student::getName)
                .collect(Collectors.toList());
        for (String name : names) {
            System.out.println(name);
        }
    }
}
