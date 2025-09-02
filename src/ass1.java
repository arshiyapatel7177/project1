import java.util.Scanner;

public class ass1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of items: ");
        int numberOfItems = sc.nextInt();

        System.out.print("Enter the price per item: ");
        double pricePerItem = sc.nextDouble();
        double totalCost = numberOfItems * pricePerItem;

        System.out.println("Total cost of purchase = " + totalCost);

        sc.close();
    }
}
