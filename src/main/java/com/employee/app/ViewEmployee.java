package com.employee.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewEmployee {

    public static void view() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "select * from employees";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                System.out.println(
                        rs.getInt("empid") + " "
                        + rs.getString("name") + " "
                        + rs.getString("dept") + " "
                        + rs.getInt("salary") + " "
                        + rs.getInt("age"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}