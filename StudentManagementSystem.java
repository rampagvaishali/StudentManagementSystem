import java.util.Scanner;
import java.io.*;

public class StudentManagementSystem {

    static String[] names = new String[100];
    static int[] rollNumbers = new int[100];
    static int[] marks = new int[100];
    static int count = 0;

    static final String FILE_NAME = "students.txt";

    static void saveStudents() {
        try (PrintWriter writer = new PrintWriter(FILE_NAME)) {
            for (int i = 0; i < count; i++) {
                writer.println(rollNumbers[i] + "," +
                    names[i] + "," + marks[i]);
            }
            System.out.println("Records saved!");
        } catch (IOException e) {
            System.out.println("Error saving records.");
        }
    }

    static void loadStudents() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                 new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null
                    && count < 100) {

                String[] data = line.split(",", 3);

                if (data.length == 3) {
                    rollNumbers[count] = Integer.parseInt(data[0]);
                    names[count] = data[1];
                    marks[count] = Integer.parseInt(data[2]);
                    count++;
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading records.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        loadStudents();

        int choice;

        do {
            System.out.println("\n=== STUDENT MANAGEMENT ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (count >= 100) {
                        System.out.println("Student limit reached!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Roll Number: ");
                    int roll = sc.nextInt();

                    System.out.print("Enter Marks: ");
                    int mark = sc.nextInt();

                    if (roll <= 0 || mark < 0 || mark > 100) {
                        System.out.println("Invalid details!");
                        break;
                    }

                    boolean exists = false;
                    for (int i = 0; i < count; i++) {
                        if (rollNumbers[i] == roll) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Roll number already exists!");
                        break;
                    }

                    names[count] = name;
                    rollNumbers[count] = roll;
                    marks[count] = mark;
                    count++;

                    saveStudents();
                    System.out.println("Student added!");
                    break;

                case 2:
                    for (int i = 0; i < count; i++) {
                        System.out.println(
                            rollNumbers[i] + " | " +
                            names[i] + " | " + marks[i]
                        );
                    }
                    if (count == 0) {
                        System.out.println("No students found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number: ");
                    int search = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (rollNumbers[i] == search) {
                            System.out.println("Name: " + names[i]);
                            System.out.println("Marks: " + marks[i]);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll Number: ");
                    int update = sc.nextInt();
                    found = false;

                    for (int i = 0; i < count; i++) {
                        if (rollNumbers[i] == update) {
                            System.out.print("New Marks: ");
                            int newMarks = sc.nextInt();

                            if (newMarks < 0 || newMarks > 100) {
                                System.out.println("Invalid marks!");
                                found = true;
                                break;
                            }

                            marks[i] = newMarks;
                            saveStudents();
                            System.out.println("Updated!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll Number: ");
                    int delete = sc.nextInt();
                    found = false;

                    for (int i = 0; i < count; i++) {
                        if (rollNumbers[i] == delete) {
                            for (int j = i; j < count - 1; j++) {
                                names[j] = names[j + 1];
                                rollNumbers[j] = rollNumbers[j + 1];
                                marks[j] = marks[j + 1];
                            }
                            count--;
                            saveStudents();
                            System.out.println("Deleted!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
