package com.ems.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.ems.model.Employee;

public class EmpDao {

    public boolean addEmployee(Employee e) {
        String sql = "INSERT INTO empms(empname, age, salary) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getEmpname());
            ps.setInt(2, e.getAge());
            ps.setDouble(3, e.getSalary());

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("addEmployee(): " + ex.getMessage());
        }
        return false;
    }

    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM empms";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("empid"),
                        rs.getString("empname"),
                        rs.getInt("age"),
                        rs.getDouble("salary")
                ));
            }

        } catch (Exception ex) {
            System.out.println("getAllEmployees(): " + ex.getMessage());
        }
        return list;
    }

    public Employee searchById(int id) {
        String sql = "SELECT * FROM empms WHERE empid=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Employee(
                        rs.getInt("empid"),
                        rs.getString("empname"),
                        rs.getInt("age"),
                        rs.getDouble("salary")
                );
            }

        } catch (Exception ex) {
            System.out.println("searchById(): " + ex.getMessage());
        }
        return null;
    }

    public boolean updateEmployee(Employee e) {
        String sql = "UPDATE empms SET empname=?, age=?, salary=? WHERE empid=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, e.getEmpname());
            ps.setInt(2, e.getAge());
            ps.setDouble(3, e.getSalary());
            ps.setInt(4, e.getEmpid());

            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("updateEmployee(): " + ex.getMessage());
        }
        return false;
    }

    public boolean deleteById(int id) {
        String sql = "DELETE FROM empms WHERE empid=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception ex) {
            System.out.println("deleteById(): " + ex.getMessage());
        }
        return false;
    }

    public List<Employee> sortEmployees(String field, String order) {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM empms ORDER BY " + field + " " + order;

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Employee(
                        rs.getInt("empid"),
                        rs.getString("empname"),
                        rs.getInt("age"),
                        rs.getDouble("salary")
                ));
            }

        } catch (Exception ex) {
            System.out.println("sortEmployees(): " + ex.getMessage());
        }
        return list;
    }

    public int getTotalEmployees() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT COUNT(*) FROM empms");
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);

        } catch (Exception ex) {
            System.out.println("getTotalEmployees(): " + ex.getMessage());
        }
        return 0;
    }

    public double getMaxSalary() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT MAX(salary) FROM empms");
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getDouble(1);

        } catch (Exception ex) {
            System.out.println("getMaxSalary(): " + ex.getMessage());
        }
        return 0;
    }

    public double getMinSalary() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT MIN(salary) FROM empms");
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getDouble(1);

        } catch (Exception ex) {
            System.out.println("getMinSalary(): " + ex.getMessage());
        }
        return 0;
    }

    public double getAverageSalary() {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT AVG(salary) FROM empms");
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getDouble(1);

        } catch (Exception ex) {
            System.out.println("getAverageSalary(): " + ex.getMessage());
        }
        return 0;
    }
}
