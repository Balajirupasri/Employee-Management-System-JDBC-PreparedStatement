package com.employee.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchEmployee {

    public static void search() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();

            String sql = "select * from employees where empid=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println(
                		 rs.getInt("empid") + " "
                                 + rs.getString("name") + " "
                                 + rs.getString("dept") + " "
                                 + rs.getInt("salary") + " "
                                 + rs.getInt("age"));
            }
            else {
                System.out.println("Employee Not Found");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}