package com.employee.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteEmployee {

    public static void delete() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            String sql = "delete from employees where empid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int i = ps.executeUpdate();

            if(i > 0)
                System.out.println("Employee Deleted Successfully");
            else
                System.out.println("Employee Not Found");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}