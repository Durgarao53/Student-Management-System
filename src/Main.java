import dao.StudentDAO;
import model.Student;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:

                    Student student = new Student();

                    System.out.print("Enter Student Name: ");
                    student.setName(sc.nextLine());

                    System.out.print("Enter Student Age: ");
                    student.setAge(sc.nextInt());

                    sc.nextLine();

                    System.out.print("Enter Student Course: ");
                    student.setCourse(sc.nextLine());

                    dao.addStudent(student);

                    break;

                case 2:

                    dao.viewStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID to Search: ");

                    int searchId = sc.nextInt();

                    dao.searchStudentById(searchId);

                    break;

                case 4:

                    System.out.print("Enter Student ID to Update: ");

                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Course: ");

                    String newCourse = sc.nextLine();

                    dao.updateStudent(updateId, newCourse);

                    break;

                case 5:

                    System.out.print("Enter Student ID to Delete: ");

                    int deleteId = sc.nextInt();

                    dao.deleteStudent(deleteId);

                    break;

                case 6:

                    System.out.println("Exiting Program...");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 6);

    }
}