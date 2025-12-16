import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    private String name;
    private int age;
    private double grade;
    private String studentId;
    private String contact;

    public Student(String name, int age, double grade, String studentId, String contact) {
        this.name = name;
        setAge(age);
        setGrade(grade);
        this.studentId = studentId;
        this.contact = contact;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getGrade() { return grade; }
    public String getStudentId() { return studentId; }
    public String getContact() { return contact; }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0)
            this.age = age;
        else
            System.out.println("❌ Age must be a positive number.");
    }

    public void setGrade(double grade) {
        if (grade >= 0 && grade <= 100)
            this.grade = grade;
        else
            System.out.println("❌ Grade must be between 0 and 100.");
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public void display() {
        System.out.println("-".repeat(40));
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Grade      : " + grade);
        System.out.println("Contact    : " + contact);
        System.out.println("-".repeat(40));
    }
}

public class StudentInformationSystem {

    private static final ArrayList<Student> students = new ArrayList<>();

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        boolean running = true;

        while (running) {
            displayMenu();                  
            int choice = readInt("Enter choice: "); 

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("Thank you for using the system!");
                    running = false;
                }
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n===== STUDENT INFORMATION SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student (ID / Name)");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
    }

    private static void addStudent() {
        System.out.print("Student ID: ");
        String id = sc.nextLine();

        System.out.print("Name: ");
        String name = sc.nextLine();

        int age = readPositiveInt("Age: ");
        double grade = readGrade("Grade: ");

        System.out.print("Contact: ");
        String contact = sc.nextLine();

        students.add(new Student(name, age, grade, id, contact));
        System.out.println("✅ Student added successfully!");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("❌ No student records found!");
            return;
        }

        System.out.printf("%-10s %-15s %-5s %-7s %-15s%n",
                "ID", "Name", "Age", "Grade", "Contact");
        System.out.println("-".repeat(60));

        for (Student s : students) {
            System.out.printf("%-10s %-15s %-5d %-7.2f %-15s%n",
                    s.getStudentId(), s.getName(),
                    s.getAge(), s.getGrade(), s.getContact());
        }
    }

    private static void searchStudent() {
        System.out.print("Enter Student ID or Name: ");
        String key = sc.nextLine().toLowerCase();
        boolean found = false;

        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(key) ||
                s.getName().toLowerCase().contains(key)) {
                s.display();
                found = true;
            }
        }

        if (!found)
            System.out.println("❌ Student not found!");
    }

    private static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        String id = sc.nextLine();

        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) {

                System.out.print("New Name: ");
                s.setName(sc.nextLine());

                s.setAge(readPositiveInt("New Age: "));
                s.setGrade(readGrade("New Grade: "));

                System.out.print("New Contact: ");
                s.setContact(sc.nextLine());

                System.out.println("✅ Student updated successfully!");
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    private static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        String id = sc.nextLine();

        Iterator<Student> it = students.iterator();
        while (it.hasNext()) {
            if (it.next().getStudentId().equalsIgnoreCase(id)) {
                it.remove();
                System.out.println("✅ Student deleted successfully!");
                return;
            }
        }
        System.out.println("❌ Student not found!");
    }

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Enter a valid number.");
            }
        }
    }

    private static int readPositiveInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                int value = Integer.parseInt(sc.nextLine());
                if (value > 0)
                    return value;
                else
                    System.out.println("❌ Age must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("❌ Enter a valid number.");
            }
        }
    }

    private static double readGrade(String message) {
        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine());
                if (value >= 0 && value <= 100)
                    return value;
                else
                    System.out.println("❌ Grade must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("❌ Enter a valid grade.");
            }
        }
    }
}
