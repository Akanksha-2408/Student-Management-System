package com.Collection.Case_Study.Main;

import com.Collection.Case_Study.Entity.Student;
import com.Collection.Case_Study.Service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService studentService = new StudentService();

        while (true) {
            System.out.println("\nMAIN MENU\n" +
                    "1. Register Student\n" +
                    "2. Approve admission\n" +
                    "3. View Rejected Admissions list\n" +
                    "4. Get Student by ID\n" +
                    "5. Update Marks by ID\n" +
                    "6. Get Sorted list of Students by Id\n" +
                    "7. Get Sorted list of Students by Name\n" +
                    "8. Get Sorted list of Students by Age\n" +
                    "9. Get Sorted list of Students by Marks\n" +
                    "10. Get Highest Marks\n" +
                    "11. Get Lowest Marks\n" +
                    "12. Get Average Marks\n" +
                    "13. Get Top 3 Students\n" +
                    "14. Students Data\n" +
                    "15. Exit\n");

            System.out.print("Enter your choice: ");
            String input = sc.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    studentService.RegisterStudent();
                    break;

                case 2:
                    studentService.approveAdmission();
                    break;

                case 3:
                    studentService.printRejectList();
                    break;

                case 4:
                    studentService.getStudentById();
                    break;

                case 5:
                    System.out.print("Enter Student ID to update marks: ");
                    long id = sc.nextLong();
                    sc.nextLine();
                    studentService.updateMarks(id);
                    break;

                case 6:
                    List<Student> sortid = studentService.getSortedListOfStudents("id");
                    sortid.forEach(System.out::println);
                    break;

                case 7:
                    List<Student> sortname = studentService.getSortedListOfStudents("name");
                    sortname.forEach(System.out::println);
                    break;

                case 8:
                    List<Student> sortage = studentService.getSortedListOfStudents("age");
                    sortage.forEach(System.out::println);
                    break;

                case 9:
                    List<Student> sortmarks = studentService.getSortedListOfStudents("marks");
                    sortmarks.forEach(System.out::println);
                    break;

                case 10:
                    System.out.println("Highest Marks: " + studentService.getHighestMarks());  //how this can be done differently?
                    break;

                case 11:
                    System.out.println("Lowest Marks: " + studentService.getLowestMarks());
                    break;

                case 12:
                    System.out.println("Average Marks: " + studentService.getAverageMarks());
                    break;

                case 13:
                    List<Student> top3 = studentService.getTop3Students();
                    System.out.println("Top 3 Students:");
                    top3.forEach(System.out::println);
                    break;

                case 14:
                    studentService.studentData();
                    break;

                case 15:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
