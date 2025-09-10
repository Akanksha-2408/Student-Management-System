package com.Collection.Case_Study.Service;

import com.Collection.Case_Study.Entity.Student;
import com.Collection.Case_Study.Repository.StudentRepo;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class StudentService implements StudentRepo {

    static Scanner sc = new Scanner(System.in);
    List<Student> list = new ArrayList<>();
    Queue<Student> queue = new LinkedList<Student>();
    ConcurrentHashMap<Long, Student> studentMap = new ConcurrentHashMap<>();
    Map<Long, Student> map = new HashMap<>();
    List<Student> rejectList = new ArrayList<>();

    @Override
    public ConcurrentHashMap<Long, Student> RegisterStudent() {
        try {
            System.out.println("Enter student name: ");
            String name = sc.nextLine();
            String regex = "^[a-z A-Z]+$";
            if (name.matches(regex)) {
                System.out.println("Enter student age: ");
                byte age = Byte.parseByte(sc.nextLine());
                System.out.println("Enter student marks: ");
                float marks = Float.parseFloat(sc.nextLine());
                Student student = new Student(name, age, marks);
                queue.add(student);
                if (studentMap.putIfAbsent(student.getId(), student) == null) {
                    System.out.println("Student has been registered successfully");
                } else {
                    System.out.println("Student with this name is already registered.");
                }
            } else {
                System.out.println("Invalid student name");
            }
        }catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter numeric values for age and marks.");
        } catch (Exception e) {
                System.out.println("An error occurred: " + e.getMessage());
        }
        return studentMap;
    }

    @Override
    public void approveAdmission() {

        List<Student> action = null;

        if (queue.isEmpty()) {
            System.out.println("No pending admission requests.");
        }
        else {
            System.out.println("Admission Requests:");
            for (Student s : queue) {
                System.out.println(s);
            }

            System.out.println("\nEnter your Choice:\n" +
                    "1. Approve Admission Requests\n" +
                    "2. Reject Admission Requests\n" +
                    "3. Exit\n");
            int choice = 0;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Choice must be a number !");
            }
            switch (choice) {
                case 1:
                    approve();
                    break;
                case 2:
                    reject();
                    break;
                case 3:
                    System.exit(0);
                default:
                    System.out.println("Invalid choice !");
            }
        }
    }

    @Override
    public void printRejectList() {
        System.out.println("Rejected Requests:\n");
        rejectList.forEach(System.out::println);
    }

    @Override
    public Student getStudentById() {
        System.out.print("Enter student Id: ");
        long studentId = sc.nextLong();
        sc.nextLine();

        Student data = map.get(studentId);

        if (data == null) {
            System.out.println("Student ID " + studentId + " not found!");
        } else {
            System.out.println("Student found: " + data);
        }

        return data;
    }

    @Override
    public Student updateMarks(Long id) {
        if (!map.containsKey(id)) {
            System.out.println("Student with ID " + id + " not found.");
            return null;
        }

        System.out.print("Enter new marks: ");
        float newMarks = sc.nextFloat();
        sc.nextLine(); // consume newline

        return map.computeIfPresent(id, (key, student) -> {
            System.out.println("Updating marks for student: " + student.getName() +
                    " (Old Marks: " + student.getMarks() + ")");
            student.setMarks(newMarks);
            System.out.println("Marks updated to: " + student.getMarks());
            return student;
        });
    }

    @Override
    public List<Student> getSortedListOfStudents(String criteria) {
        return map.values()
                .stream()
                .sorted(switch (criteria.toLowerCase()) {
                    case "id" -> Comparator.comparing(Student::getId);
                    case "name" -> Comparator.comparing(Student::getName);
                    case "age" -> Comparator.comparing(Student::getAge);
                    case "marks" -> Comparator.comparing(Student::getMarks);
                    default -> Comparator.comparing(Student::getId);
                })
                .collect(Collectors.toList());
    }

    @Override
    public Student getHighestMarks() {
        return map.values().stream()
                .max(Comparator.comparing(Student::getMarks))
                .orElse(null);
    }

    @Override
    public Student getLowestMarks() {
        return map.values().stream()
                .min(Comparator.comparing(Student::getMarks))
                .orElse(null); // safe if map is empty
    }

    @Override
    public float getAverageMarks() {
        Collection<Student> students = map.values();
        if (students.isEmpty()) return Float.NaN;
        float sum = 0;
        for (Student s : students) {
            sum += s.getMarks();
        }
        return sum / students.size();
    }

    @Override
    public List<Student> getTop3Students() {
        return map.values()
                .stream()
                .sorted(Comparator.comparing(Student::getMarks).reversed()) // sort by marks descending
                .limit(3) // pick top 3
                .collect(Collectors.toList());
    }

    @Override
    public void studentData() {
        for (Student s : map.values()) {
            System.out.println(s.toString());
        }
    }

    //Helper methods
    public void approve() {
        System.out.println("Enter student name to approve: ");
        String nameToApprove = sc.nextLine();

        Student studentToApprove = null;

        for (Student s : queue) {
            if (s.getName().equalsIgnoreCase(nameToApprove)) {
                studentToApprove = s;
                break;
            }
        }

        if (studentToApprove != null) {
            queue.remove(studentToApprove);
            map.put(studentToApprove.getId(), studentToApprove);
            System.out.println("Student Approved: " + studentToApprove);
        } else {
            System.out.println("Student not found in the admission queue.");
        }

    }

    public void reject() {
        String nameToReject = "";
        try {
            System.out.println("Enter student name to reject: ");
            nameToReject = sc.nextLine();

            Student studentToReject = null;

            for (Student s : queue) {
                if (s.getName().equalsIgnoreCase(nameToReject)) {
                    studentToReject = s;
                    break;
                }
            }

            if (studentToReject != null) {
                queue.remove(studentToReject);
                rejectList.add(studentToReject);
                System.out.println("Student Rejected: " + studentToReject);
            } else {
                System.out.println("Student not found in the admission queue.");
            }
        } catch(InputMismatchException e) {
            System.out.println("Student name must be a String !");
        } catch(Exception e) {
            System.out.println("An unexpected error occured " + e.getMessage());
        }
    }

}