package com.cambridge.jdbcexample;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO{
    private final String url="jdbc:mysql://localhost:3306/studentmangement";
    private final String username="root";
    private final String password="Cambridge@2003";
    public boolean addStudent(int id, String name, String email){
        String query = "INSERT INTO student(id, name, email) VALUES (?, ?, ?)";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection(url,username,password);
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);
            ps.setString(2,name);
            ps.setString(3,email);
            int rows = ps.executeUpdate();
            ps.close();
            con.close();
            return rows > 0;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    public void getStudentById(int id){

        String query="SELECT * FROM student WHERE id = ?";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection(url, username, password);

            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);

            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                System.out.println("ID: " +rs.getInt("id"));
                System.out.println("Name: " +rs.getString("name"));
                System.out.println("Email: " +rs.getString("email"));
            }else{
                System.out.println("student not found");
            }
            rs.close();
            ps.close();
            con.close();

        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void getAllStudents(){

        String query="SELECT * FROM student";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, username, password);
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("ID: " +rs.getInt("id"));
                System.out.println("Name: " +rs.getString("name"));
                System.out.println("Email: " +rs.getString("email"));
            }
            rs.close();
            ps.close();
            con.close();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public boolean updateStudentEmail(int id,String newEmail){

        String query="UPDATE student SET email = ? WHERE id = ?";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection(url,username,password);

            PreparedStatement ps=con.prepareStatement(query);
            ps.setString(1, newEmail);
            ps.setInt(2, id);
            int rows=ps.executeUpdate();

            ps.close();
            con.close();
            return rows > 0;

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }
    public boolean deleteStudent(int id){

        String query="DELETE FROM student WHERE id = ?";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection(url, username, password);

            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            ps.close();
            con.close();
            return rows > 0;

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }
}