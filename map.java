import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class map {
    static class Student {
        String name;
        double marks;

        Student(String name, double marks) {
            this.name = name;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return "Name: " + name + ", Marks: " + marks;
        }
    }

    public static void main(String[] args) {
        Map<Integer, Student> students = new HashMap<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add student");
            System.out.println("2. Search student");
            System.out.println("3. Remove student");
            System.out.println("4. Display all students");
            System.out.println("5. Update student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter roll number: ");
                    int addRoll = scanner.nextInt();
                    scanner.nextLine();
                    if (students.containsKey(addRoll)) {
                        System.out.println("A student with this roll number already exists.");
                        break;
                    }
                    System.out.print("Enter student name: ");
                    String addName = scanner.nextLine();
                    System.out.print("Enter marks: ");
                    double addMarks = scanner.nextDouble();
                    students.put(addRoll, new Student(addName, addMarks));
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    System.out.print("Enter roll number to search: ");
                    int searchRoll = scanner.nextInt();
                    Student foundStudent = students.get(searchRoll);
                    System.out.println(foundStudent == null
                            ? "Student not found."
                            : "Roll No: " + searchRoll + ", " + foundStudent);
                    break;

                case 3:
                    System.out.print("Enter roll number to remove: ");
                    int removeRoll = scanner.nextInt();
                    if (students.remove(removeRoll) != null) {
                        System.out.println("Student removed successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        students.forEach((roll, student) -> System.out.println("Roll No: " + roll + ", " + student));
                    }
                    break;

                case 5:
                    System.out.print("Enter roll number to update: ");
                    int updateRoll = scanner.nextInt();
                    Student studentToUpdate = students.get(updateRoll);
                    if (studentToUpdate == null) {
                        System.out.println("Student not found.");
                        break;
                    }
                    scanner.nextLine();
                    System.out.print("Enter new name: ");
                    studentToUpdate.name = scanner.nextLine();
                    System.out.print("Enter new marks: ");
                    studentToUpdate.marks = scanner.nextDouble();
                    System.out.println("Student updated successfully.");
                    break;

                case 0:
                    System.out.println("Exiting program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        scanner.close();
    }
}