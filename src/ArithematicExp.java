public class ArithematicExp {
    public static void main(String[] args) {
        double applePrice = 2.0;
        double bananaPrice = 1.5;
        int numApples = 3;
        int numBananas = 2;

        // Calculating the total cost of apples and bananas
        double totalCostApples = applePrice * numApples;
        double totalCostBananas = bananaPrice * numBananas;


        // Finding the overall total cost
        double totalPrice = totalCostApples + totalCostBananas;


        System.out.println("Total Cost of Apples: $" + totalCostApples);
        System.out.println("Total Cost of Bananas: $" + totalCostBananas);
        System.out.println("Overall Total Cost: $" + totalPrice);
    }
}
