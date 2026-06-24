package com.tka;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class Employee extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response
            ) throws ServletException, IOException {

        PrintWriter out = response.getWriter();

        try {

            int empId = Integer.parseInt(request.getParameter("empid"));

            String firstName = request.getParameter("Fname");
            String lastName = request.getParameter("Lname");

            String ageStr = request.getParameter("age");
            int age = Integer.parseInt(ageStr);

            String email = request.getParameter("email");

            String mobNo = request.getParameter("mobNo");
            long phoneNo = Long.parseLong(mobNo);

            String address = request.getParameter("adress");

            String city = request.getParameter("city");
            String state = request.getParameter("state");
            String country = request.getParameter("country");

            String department = request.getParameter("department");
            String designation = request.getParameter("designation");

            String salary = request.getParameter("salary");
            String hireDate = request.getParameter("hireDate");

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/batch432",
                    "root",
                    "root");

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Employee VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");

            ps.setInt(1, empId);
            ps.setString(2, firstName);
            ps.setString(3, lastName);

            ps.setString(4, "Male"); 
            ps.setInt(5, age);

            ps.setString(6, email);

            ps.setLong(7, phoneNo);

            ps.setString(8, address);

            ps.setString(9, city);
            ps.setString(10, state);
            ps.setString(11, country);

            ps.setString(12, department);
            ps.setString(13, designation);

            ps.setString(14, salary);

            ps.setString(15, hireDate);

            int check = ps.executeUpdate();

            if (check > 0) {
                out.print("<h1 style='color:green'>Employee Added Successfully!</h1>");
                
                
            } else {
                out.print("<h1 style='color:red'>Employee Not Added!</h1>");
                
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.print("<h2 style='color:red'>" + e.getMessage() + "</h2>");
        }
    }
}