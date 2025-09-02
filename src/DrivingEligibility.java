import java.util.Scanner;
public class DrivingEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        System.out.print("Do you have a license? (yes/no): ");
        String license = sc.next();

        if (age >= 18) {
            if (license.equals("yes")) {
                System.out.println("You can drive.");
            } else {
                System.out.println("You cannot drive. No license.");
            }
        } else {
            System.out.println("You cannot drive. Too young.");
        }
    }
}





