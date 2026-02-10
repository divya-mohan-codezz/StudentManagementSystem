import java.util.ArrayList;
import java.util.Scanner;

public class studentManagement {
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);


    public static void addStudent() {
        Student s = new Student();

        System.out.print("Enter Roll Number: ");
        s.rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        s.name = sc.nextLine();

        System.out.print("Enter Age: ");
        s.age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        s.department = sc.nextLine();

        students.add(s);
        System.out.println(" Student added successfully!\n");
    }

    public static void viewStudent() {
        if (students.isEmpty()) {
            System.out.println("Student details is not available!");
            return;
        }
        for (Student s : students) {
            s.display();
        }
    }

    public static void searchById() {
        System.out.print("Enter Roll Number to search: ");
        int rollno = sc.nextInt();
        for (Student s : students) {
            if (s.rollNo == rollno) {
                System.out.println("Student Found !!");
                s.display();
                return;
            }
        }
        System.out.println("Not found !!");
    }

    public static void deleteStudent() {
        System.out.print("Enter Roll Number to search: ");
        int rollno = sc.nextInt();
        for (Student s : students) {
            if (s.rollNo == rollno) {
                students.remove(s);
                System.out.print("deleted successfully !! ");
                return;
            }
        }
        System.out.println("Not found!");
    }

    public static void main(String[] args) {
        while(true){
            System.out.println("===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice){
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudent();
                    break;
                case 3:
                    searchById();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println(" Exiting system...");
                    return;
                default:
                    System.out.println(" Invalid choice\n");
            }

        }

    }
}
