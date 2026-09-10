import java.util.Scanner;

public class Canteen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] menuItems = {"Burger", "Pizza", "Pasta", "Sandwich", "Milk Tea"};
        double[] menuPrices = {80.00, 120.00, 100.00, 70.00, 90.00};

        int totalItemsPurchased = 0;
        double totalBeforeDiscount = 0.0;
        double totalDiscountSum = 0.0;

        char continueOrder = 'Y';

        while (continueOrder == 'Y' || continueOrder == 'y') {
            System.out.println("\n=====  M E N U  =====");
            for (int i = 0; i < menuItems.length; i++) {
                System.out.println((i + 1) + ". " + menuItems[i] + " - $" + String.format("%.2f", menuPrices[i]));
            }

            System.out.println();
            System.out.print("Enter item number: ");
            int itemNum = scanner.nextInt();

            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();

            if (itemNum < 1 || itemNum > menuItems.length || quantity < 1 || quantity > 10) {
                System.out.println("\nInvalid order! Please enter a valid item and quantity.");
                System.out.print("\nDo you want to order again? (Y/N): ");
                continueOrder = scanner.next().charAt(0);
                continue;
            }

            System.out.print("Are you a student? (Y/N): ");
            char isStudentChar = scanner.next().charAt(0);
            boolean isStudent = (isStudentChar == 'Y' || isStudentChar == 'y');

            double unitPrice = menuPrices[itemNum - 1];
            double subtotal = unitPrice * quantity;

            double discountRate = 0.0;
            if (isStudent && subtotal >= 500.0) {
                discountRate = 0.15; 
            } else if (isStudent) {
                discountRate = 0.10; // 
            } else if (subtotal >= 500.0) {
                discountRate = 0.05; // 
            }

            double discountAmount = subtotal * discountRate;
            double orderTotal = subtotal - discountAmount;

            System.out.println("\nSubtotal: $" + String.format("%.2f", subtotal));
            System.out.println("Discount: $" + String.format("%.2f", discountAmount));
            System.out.println("Order total: $" + String.format("%.2f", orderTotal));

            totalItemsPurchased += quantity;
            totalBeforeDiscount += subtotal;
            totalDiscountSum += discountAmount;

            System.out.println();
            System.out.print("Do you want to order again? (Y/N): ");
            continueOrder = scanner.next().charAt(0);
        }

        double finalAmount = totalBeforeDiscount - totalDiscountSum;

        System.out.println("\n===== ORDER SUMMARY =====");
        System.out.println("Total items: " + totalItemsPurchased);
        System.out.println("Total before discount: $" + String.format("%.2f", totalBeforeDiscount));
        System.out.println("Total discount: $" + String.format("%.2f", totalDiscountSum));
        System.out.println("Final amount: $" + String.format("%.2f", finalAmount));
        System.out.println("Thank you for ordering!");

        scanner.close();
    }
}