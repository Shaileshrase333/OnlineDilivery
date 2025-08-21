package ExceptionHandling16July.OnlineDilivery;

import java.util.Scanner;

public class DeliverySlot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter delivery hour (9 to 21): ");
            int hour = sc.nextInt();

            if (hour < 9 || hour > 21)
                throw new DeliverySlotUnavailableException("Slot not available!");

            System.out.println("Slot booked at " + hour + ":00");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Thank you for using the slot system.");
        }

        sc.close();
    }
}
