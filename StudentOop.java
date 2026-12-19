
class Student {
    String name;
    int rollNumber;
    int marks;

    // Parameterized constructor
    Student(String name, int rollNumber, int marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Method to display student details
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }
}

public class StudentOop {
    public static void main(String[] args) {

        // Creating first object
        Student s1 = new Student("Rahul", 101, 85);

        // Creating second object
        Student s2 = new Student("Aman", 102, 90);

        System.out.println("Student 1:");
        s1.displayDetails();

        System.out.println("\nStudent 2:");
        s2.displayDetails();
    }
}
