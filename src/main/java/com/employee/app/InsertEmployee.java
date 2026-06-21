package com.employee.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertEmployee {

    public static void insert() {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DBConnection.getConnection();

            String sql = "insert into employees values(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);
            System.out.print("Enter Employee Id: ");
            ps.setInt(1, sc.nextInt());

            System.out.print("Enter Name: ");
            ps.setString(2, sc.next());

            System.out.print("Enter Department: ");
            ps.setString(3, sc.next());

            System.out.print("Enter Salary: ");
            ps.setDouble(4, sc.nextDouble());

            System.out.print("Enter Age: ");
            ps.setInt(5, sc.nextInt());
            int i = ps.executeUpdate();

            if(i > 0)
                System.out.println("Employee Inserted Successfully");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}