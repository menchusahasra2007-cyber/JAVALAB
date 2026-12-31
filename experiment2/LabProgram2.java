
class Student {
    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class LabProgram2 {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Sahasra");
        Student s2 = new Student(102, "Priya");
        Student s3 = new Student(103, "Ravi");

        System.out.println("Student 1:");
        s1.display();

        System.out.println("\nStudent 2:");
        s2.display();

        System.out.println("\nStudent 3:");
        s3.display();

        System.out.println("\nStack Memory: s1, s2, s3");
        System.out.println("Heap Memory: Three Student objects");
    }
}
