package com.hostel.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
import com.hostel.db.DBConnection;

public class RoomManager {

    public static void addRoom() {
        try {
            Connection con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Room Number: ");
            String number = sc.nextLine();

            System.out.print("Capacity: ");
            int capacity = sc.nextInt();

            System.out.print("Rent: ");
            double rent = sc.nextDouble();

            String sql = "INSERT INTO rooms(room_number,capacity,rent) VALUES(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, number);
            ps.setInt(2, capacity);
            ps.setDouble(3, rent);
            ps.executeUpdate();

            System.out.println("Room Added Successfully!");
        } 
        catch(Exception e) {
            e.printStackTrace();
        }
    }
}