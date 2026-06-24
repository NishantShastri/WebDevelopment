package demo1;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class StudentLogin extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		PrintWriter out = response.getWriter();

		String name = request.getParameter("name");
		String password = request.getParameter("password");

		try {

			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch432", "root", "root");

			PreparedStatement ps = con.prepareStatement("SELECT * FROM Student WHERE name=? AND password=?");

			ps.setString(1, name);
			ps.setString(2, password);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				request.setAttribute("name", rs.getString("name"));

				request.setAttribute("age", rs.getInt("age"));

				request.setAttribute("department", rs.getString("department"));

				request.setAttribute("phoneNumber", rs.getLong("phoneNumber"));

				RequestDispatcher rd = request.getRequestDispatcher("profile.jsp");

				rd.forward(request, response);

			} else {

				out.print("<h2>Invalid Username or Password</h2>");

			}

			con.close();

		} catch (Exception e) {

			e.printStackTrace();

			out.print("<h2 style='color:red'>" + e.getMessage() + "</h2>");
		}
	}
}
