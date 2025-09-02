import java.util.Scanner;
public class ProductPrice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter product category (A/B/C): ");
        String category = sc.next();
        System.out.print("Is customer eligible for discount? (yes/no): ");
        String discount = sc.next();
        double price = 0;
        if (category.equals("A")) {
            price = 100;
        } else if (category.equals("B")) {
            price = 200;
        } else if (category.equals("C")) {
            price = 300;
        } else {
            System.out.println("Invalid category!");
        }
        if (price > 0) {
            if (discount.equals("yes")) {
                price = price - 10;
            }
            System.out.println("Final Price: " + price);
        }
    }
}
