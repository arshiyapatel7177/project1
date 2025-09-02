import java.util.Scanner;
public class StudentInfo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student's name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student's age: ");
        int age = scanner.nextInt();

        System.out.print("Enter student's grade (A/B/C...): ");
        char grade = scanner.next().charAt(0);
        scanner.nextLine();

        System.out.print("Enter student's favorite subject: ");
        String subject = scanner.nextLine();

        System.out.println("\n--- Student Information ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Grade: " + grade);
        System.out.println("Favorite Subject: " + subject);

        scanner.close();
    }
}

