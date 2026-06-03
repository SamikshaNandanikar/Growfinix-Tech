import java.util.*;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Marks: " + marks;
    }
}

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<Integer, Student> students = new HashMap<>();

        students.put(1, new Student(1, "Amit", 85));
        students.put(2, new Student(2, "Priya", 90));

        System.out.print("Enter Student ID to Search: ");
        int id = sc.nextInt();

        if (students.containsKey(id)) {
            System.out.println(students.get(id));
        } else {
            System.out.println("Student Not Found");
        }

        System.out.println("\nAll Students:");
        for (Student s : students.values()) {
            System.out.println(s);
        }

        sc.close();
    }
}
