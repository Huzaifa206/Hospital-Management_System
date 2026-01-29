/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospital.management.system;
import java.sql.*;
import javax.swing.JOptionPane;
public class UserLoginClass {
   ConnectionToDB conn = new ConnectionToDB();
   Connection connection = conn.establishConnection();
   
   Statement st = null;
   PreparedStatement pst = null;
   ResultSet rs = null;
   String Username,Password,DoctorDept,illness;
   
   public boolean login(String username, String password, String userType) {
        String tableName;
        if (userType.equals("Patient")) {
            tableName = "tbl_Patient";
        } else {
            tableName = "tbl_Doctor";
        }
        String sql = "SELECT * FROM " + tableName + " WHERE Username = ? AND Password = ?";
        try {
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);
            ResultSet rs = pst.executeQuery();
            boolean exists = rs.next();
            rs.close();
            pst.close();
            return exists;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Login Error: " + e.getMessage());
            return false;
        }
    }

    public boolean userExists(String username, String userType) {
        String tableName;
        if (userType.equals("Patient")) {
            tableName = "tbl_Patient";
        } else {
            tableName = "tbl_Doctor";
        }
        String sql = "SELECT COUNT(*) FROM " + tableName + " WHERE Username = ?";
        try {
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();
            rs.next();
            int count = rs.getInt(1);
            rs.close();
            pst.close();
            return count > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "User Check Error: " + e.getMessage());
            return false;
        }
    }

    public boolean addUser(String username, String password, String userType) {
        String tableName;
        if (userType.equals("Patient")) {
            tableName = "tbl_Patient";
        } else {
            tableName = "tbl_Doctor";
        }
        String sql = "INSERT INTO " + tableName + " (Username, Password) VALUES (?, ?)";
        try {
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);
            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Add User Error: " + e.getMessage());
            return false;
        }
    }

    public boolean updateUser(String username, String newPassword, String userType) {
        String tableName;
        if (userType.equals("Patient")) {
            tableName = "tbl_Patient";
        } else {
            tableName = "tbl_Doctor";
        }
        String sql = "UPDATE " + tableName + " SET Password = ? WHERE Username = ?";
        try {
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setString(1, newPassword);
            pst.setString(2, username);
            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Update User Error: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteUser(String username, String userType) {
        String tableName;
        if (userType.equals("Patient")) {
            tableName = "tbl_Patient";
        } else {
            tableName = "tbl_Doctor";
        }
        String sql = "DELETE FROM " + tableName + " WHERE Username = ?";
        try {
            PreparedStatement pst = connection.prepareStatement(sql);
            pst.setString(1, username);
            int rows = pst.executeUpdate();
            pst.close();
            return rows > 0;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Delete User Error: " + e.getMessage());
            return false;
        }
    }
}
