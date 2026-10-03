import java.util.Scanner;

public class HouseholdData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter house number: ");
        int houseNumber = sc.nextInt();

        System.out.print("Enter number of family members: ");
        int familyMembers = sc.nextInt();

        System.out.print("Enter water consumed in litres: ");
        double waterConsumed = sc.nextDouble();

        System.out.print("Enter water usage status (e.g., A, H, L): ");
        char usageStatus = sc.next().charAt(0);
        double consumption = sc.nextDouble();

        System.out.println("\n--- Household Details ---");
        System.out.println("House Number: " + houseNumber);
        System.out.println("Number of family members: " + familyMembers);
        System.out.println("Water consumed in litres: " + waterConsumed);
        System.out.println("Water usage status: " + usageStatus);
        
        int billAmount;
        if (consumption <= 500) {
            billAmount = 100;
        } else {
            billAmount = 200;
        }
        
        System.out.println("The water bill is Rs." + billAmount);

        sc.close();
    }
}