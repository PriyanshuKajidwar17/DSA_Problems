import java.util.*;

// main class
public class Inheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Class_ten obj1 = new Class_ten();
        obj1.get_info(sc);
        obj1.get_data(sc);
        obj1.put_info();
        obj1.put_data();
        sc.close();
    }
}

class Student {
    int rollno;
    String name;

    void get_info(Scanner sc) {
        System.out.print("Enter roll number of the Student: ");
        rollno = sc.nextInt();
        sc.nextLine(); // Consume the newline character after nextInt()
        System.out.print("Enter Name of the student: ");
        name = sc.nextLine(); // Use nextLine() to allow full names with spaces
    }

    void put_info() {
        System.out.println("Roll number of student is: " + rollno);
        System.out.println("Name of the Student: " + name);
    }
}

class Class_ten extends Student {
    int room;
    String teacher_name;

    void get_data(Scanner sc) {
        System.out.print("Enter how many benches in class: ");
        room = sc.nextInt();
        sc.nextLine(); // Consume the newline character
        System.out.print("Enter name of the teacher: ");
        teacher_name = sc.nextLine(); // Use nextLine() for full names
    }

    void put_data() {
        System.out.println("Total benches are: " + room);
        System.out.println("Name of the teacher is: " + teacher_name);
    }
}
