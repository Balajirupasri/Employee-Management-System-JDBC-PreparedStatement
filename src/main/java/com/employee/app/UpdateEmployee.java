package com.employee.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateEmployee {

    public static void update() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New salary: ");
            int salary = sc.nextInt();

            String sql = "update employees set salary=? where empid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, salary);
            ps.setInt(2, id);

            int i = ps.executeUpdate();

            if(i > 0)
                System.out.println("Employee Updated Successfully");
            else
                System.out.println("Employee Not Found");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}