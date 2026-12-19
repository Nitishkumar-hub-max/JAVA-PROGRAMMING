
class Student {
    String name;
    int rollNumber;
    int marks;

    Student(){
        name="Pankaj Kumar.";
        rollNumber=250067;
        marks=100;
        
    }

    Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    

    
    Student(String name, int rollNumber, int marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    
    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks: " + marks);
    }
}

public class StudentConstructor{
    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student("Rahul", 101, 85);
        Student s3 = new Student("Rahul", 101);


        System.out.println("Student 1:");
        s1.displayDetails();

        System.out.println("\nStudent 2:");
        s2.displayDetails();

        System.out.println("\nStudent 2:");
        s3.displayDetails();


       
    }
}

