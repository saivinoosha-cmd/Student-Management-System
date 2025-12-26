import java.util.*;
import java.io.*;

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {

        loadFromFile();
        int choice;

        do {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = getValidInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    saveToFile();
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        sc.close();
    }

    // ---------- ADD ----------
    static void addStudent() {

        int roll;
        while (true) {
            System.out.print("Enter Roll Number: ");
            roll = getValidInt();

            if (roll <= 0) {
                System.out.println("Roll number must be positive.");
            } else if (rollExists(roll)) {
                System.out.println("Roll number already exists.");
            } else {
                break;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        double cgpa;
        while (true) {
            System.out.print("Enter CGPA: ");
            if (sc.hasNextDouble()) {
                cgpa = sc.nextDouble();
                sc.nextLine();
                break;
            } else {
                System.out.println("Please enter a valid CGPA.");
                sc.nextLine();
            }
        }

        students.add(new Student(roll, name, dept, cgpa));
        saveToFile();
        System.out.println("Student added successfully!");
    }

    // ---------- VIEW ----------
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // ---------- SEARCH ----------
    static void searchStudent() {
        System.out.print("Enter Roll Number to search: ");
        int roll = getValidInt();

        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                System.out.println("Student Found:");
                System.out.println(s);
                return;
            }
        }
        System.out.println("Student not found.");
    }

    // ---------- UPDATE ----------
    static void updateStudent() {
        System.out.print("Enter Roll Number to update: ");
        int roll = getValidInt();

        for (Student s : students) {
            if (s.getRollNumber() == roll) {

                System.out.print("Enter new Name: ");
                s.setName(sc.nextLine());

                System.out.print("Enter new Department: ");
                s.setDepartment(sc.nextLine());

                double cgpa;
                while (true) {
                    System.out.print("Enter new CGPA: ");
                    if (sc.hasNextDouble()) {
                        cgpa = sc.nextDouble();
                        sc.nextLine();
                        break;
                    } else {
                        System.out.println("Please enter a valid CGPA.");
                        sc.nextLine();
                    }
                }

                s.setCgpa(cgpa);
                saveToFile();
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    // ---------- DELETE ----------
    static void deleteStudent() {
        System.out.print("Enter Roll Number to delete: ");
        int roll = getValidInt();

        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            Student s = it.next();
            if (s.getRollNumber() == roll) {
                it.remove();
                saveToFile();
                System.out.println("Student deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    // ---------- HELPERS ----------
    static boolean rollExists(int roll) {
        for (Student s : students) {
            if (s.getRollNumber() == roll) return true;
        }
        return false;
    }

    static int getValidInt() {
        while (!sc.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            sc.nextLine();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }

    // ---------- FILE HANDLING ----------
    static void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                students.add(new Student(
                        Integer.parseInt(d[0]),
                        d[1],
                        d[2],
                        Double.parseDouble(d[3])
                ));
            }
        } catch (Exception e) {
            System.out.println("Error loading data.");
        }
    }

    static void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                pw.println(
                        s.getRollNumber() + "," +
                        s.getName() + "," +
                        s.getDepartment() + "," +
                        s.getCgpa()
                );
            }
        } catch (IOException e) {
            System.out.println("Error saving data.");
        }
    }
}
