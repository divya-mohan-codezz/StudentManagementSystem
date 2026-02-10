import java.sql.SQLOutput;

public class Student {

    int rollNo;

    String name;
    int age;
    String department;


    void display() {
        System.out.println("Roll No    : " + rollNo);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Department : " + department);
        System.out.println("-------------------------");
    }
}
