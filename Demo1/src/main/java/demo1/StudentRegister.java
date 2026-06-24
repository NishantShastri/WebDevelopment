package demo1;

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
public class StudentRegister extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		PrintWriter out = response.getWriter();

		try {

			String name = request.getParameter("name");

			int age = Integer.parseInt(request.getParameter("age"));

			String department = request.getParameter("department");

			long phoneNumber = Long.parseLong(request.getParameter("phoneNumber"));

			String email = request.getParameter("email");

			String password = request.getParameter("password");

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch432", "root", "root");

			PreparedStatement ps = con.prepareStatement(
					"INSERT INTO Student(name,age,department,phoneNumber,email,password) VALUES(?,?,?,?,?,?)");

			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setString(3, department);
			ps.setLong(4, phoneNumber);
			ps.setString(5, email);
			ps.setString(6, password);

			int check = ps.executeUpdate();

			if (check > 0) {

				RequestDispatcher rd = request.getRequestDispatcher("login.html");

				rd.forward(request, response);

			} else {

				out.print("<h1 style='color:red'>Registration Failed!</h1>");
			}

			con.close();

		} catch (Exception e) {

			e.printStackTrace();

			out.print("<h2 style='color:red'>" + e.getMessage() + "</h2>");
		}
	}
}