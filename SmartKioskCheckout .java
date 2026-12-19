import java.util.Scanner;

public class SmartKioskCheckout {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== SMART KIOSK =====");
        System.out.println("1. Data Bundle  - UGX 5,000");
        System.out.println("2. Voice Combo  - UGX 10,000");
        System.out.println("3. Fiber Top-Up - UGX 25,000");
        System.out.print("Select package: ");
        int choice = sc.nextInt();

        double price;
        String pkg;
        switch (choice) {
            case 1:
                price = 5000;  pkg = "Data Bundle";  break;
            case 2:
                price = 10000; pkg = "Voice Combo";  break;
            case 3:
                price = 25000; pkg = "Fiber Top-Up"; break;
            default:
                System.out.println("Invalid choice. Exiting.");
                sc.close();
                return;
        }

        System.out.print("Are you a verified student? (true/false): ");
        boolean isVerified = sc.nextBoolean();
        System.out.print("Enter wallet balance (UGX): ");
        double balance = sc.nextDouble();

        double payable = price;
        if (isVerified) {
            if (price >= 10000) {                 // nested if
                payable = price * (1 - 0.12);
                System.out.printf("12%% student discount applied. Saved UGX %,.2f%n",
                        price - payable);
            }
        }

        if (balance >= payable) {
            balance -= payable;
            System.out.printf("Purchased: %s%n", pkg);
            System.out.printf("Amount paid: UGX %,.2f%n", payable);
            System.out.printf("New wallet balance: UGX %,.2f%n", balance);
        } else {
            System.out.printf("WARNING: Insufficient funds. Need UGX %,.2f but have UGX %,.2f%n",
                    payable, balance);
        }
        sc.close();
    }
}
