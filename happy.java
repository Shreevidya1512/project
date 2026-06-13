import java.util.Scanner;

class Student {
    String name;
    String usn;
    float cgpa;

    
    void display() {
        System.out.println("Name: " + name);
        System.out.println("USN: " + usn);
        System.out.println("CGPA: " + cgpa);
        System.out.println();
    }
}

public class happy {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {

            students[i] = new Student();

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Enter Name: ");
            students[i].name = sc.next();

            System.out.print("Enter USN: ");
            students[i].usn = sc.next();

            System.out.print("Enter CGPA: ");
            students[i].cgpa = sc.nextFloat();
        }

        System.out.println("\nStudent Details:");

        for (int i = 0; i < n; i++) {
            students[i].display();
        }

        sc.close();
    }
}