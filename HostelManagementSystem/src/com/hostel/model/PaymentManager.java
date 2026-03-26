package com.hostel.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
import com.hostel.db.DBConnection;

public class PaymentManager {

    public static void addPayment() {
        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Tenant ID: ");
            int tenantId = sc.nextInt();

            System.out.print("Amount Paid: ");
            double amount = sc.nextDouble();
            sc.nextLine();

            System.out.print("Month: ");
            String month = sc.nextLine();

            String sql = "INSERT INTO payments(tenant_id,amount,payment_date,month) VALUES(?,?,CURDATE(),?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, tenantId);
            ps.setDouble(2, amount);
            ps.setString(3, month);
            ps.executeUpdate();

            System.out.println("Payment Recorded!");
        } 
        catch(Exception e) {
            e.printStackTrace();
        }
    }
}
