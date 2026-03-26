package com.hostel.main;

import java.util.Scanner;
import com.hostel.model.RoomManager;
import com.hostel.model.TenantManager;
import com.hostel.model.PaymentManager;

public class HostelApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("\n===== HOSTEL MANAGEMENT =====");
            System.out.println("1. Add Room");
            System.out.println("2. Add Tenant");
            System.out.println("3. Record Payment");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch(choice) {
                case 1: RoomManager.addRoom(); break;
                case 2: TenantManager.addTenant(); break;
                case 3: PaymentManager.addPayment(); break;
                case 4: System.exit(0);
                default: System.out.println("Invalid choice");
            }
        }
    }
}