package com.ems;

import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(Employee e) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO employee(name, salary) VALUES (?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, e.name);
            ps.setDouble(2, e.salary);

            ps.executeUpdate();
            System.out.println("Employee Added!");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void viewEmployees() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM employee");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " " +
                    rs.getString("name") + " " +
                    rs.getDouble("salary")
                );
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}