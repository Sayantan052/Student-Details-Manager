import java.util.Scanner;

class student_details
{
    int rollNo;
    String name;
    long id;
    String department;
    static String college="Swami Vivekananda Institute of Modern Science";

    void input_details()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("\nEnter the Student Name:");
        this.name=sc.nextLine();
        System.out.print("Enter the Department:");
        this.department=sc.nextLine();
        System.out.print("Enter the Student Roll no:");
        this.rollNo=sc.nextInt();
        System.out.print("Enter the Student ID:");
        this.id=sc.nextLong();
        
    }

    @Override
public String toString() {
    return "\nNAME: " + name +
            "\nDEPATMENT: " + department +
           "\nROLL NO: " + rollNo +
           "\nSTUDENT ID: " + id +
           "\nCOLLEGE: " + college;
}
}
public class Student {
    
    public static void main(String[] args) {
        student_details[] students =new student_details[3];
        for(int i=0;i<3;i++)
        {
            students[i]=new student_details();
            students[i].input_details();
        }
        System.out.println("The Student Details are:");
        for(student_details s : students)
        {
            System.out.println(s);
        }
    }
    
}