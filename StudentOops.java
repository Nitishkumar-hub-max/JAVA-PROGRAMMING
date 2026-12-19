class Student{
    String name;
    int roll;

    

    void displayDetails(){
        System.out.println("Name:"+name);
        System.out.println("RollNumber:"+roll);
        
    }
    
}

public class StudentOops{
    public static void main(String[] args) {
        Student s1=new Student();
        s1.name="Nitish Kumar.";
        s1.roll=2502086;

        Student s2=new Student();
        s2.name="Pankaj Kumar.";
        s2.roll=2502088;

        System.out.println("Stdent 1 detaisl:");
        s1.displayDetails();

        System.out.println("\nStdent 2 detaisl:");
        s2.displayDetails();



        


        
    }
}