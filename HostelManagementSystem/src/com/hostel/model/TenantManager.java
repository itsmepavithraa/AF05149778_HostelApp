package com.hostel.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
import com.hostel.db.DBConnection;

public class TenantManager {

    public static void addTenant() {
        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Tenant Name: ");
            String name = sc.nextLine();

            System.out.print("Phone: ");
            String phone = sc.nextLine();

            System.out.print("Room ID to Allocate: ");
            int roomId = sc.nextInt();

            String sql = "INSERT INTO tenants(name,phone,room_id,join_date) VALUES(?,?,?,CURDATE())";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setInt(3, roomId);
            ps.executeUpdate();

            System.out.println("Tenant Added Successfully!");
        } 
        catch(Exception e) {
            e.printStackTrace();
        }
    }
}
