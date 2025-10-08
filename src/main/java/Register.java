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

@WebServlet("/register")   //Annotation based url mapping
public class Register extends HttpServlet{
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException{
		PrintWriter out = res.getWriter();
		
		String name = req.getParameter("name");
		String userName = req.getParameter("userName");
		String password = req.getParameter("pwd");
		String cnfPassword = req.getParameter("cnfPwd");
		
		String dbURL = "jdbc:mysql://localhost:3306/university";
		String dbUserName = "root";
		String dbPassword = "";
		String query = "insert into student values(?,?,?)";
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection conn = DriverManager.getConnection(dbURL, dbUserName, dbPassword);
			
			PreparedStatement ps = conn.prepareStatement(query);
			
			ps.setString(1, name);
			ps.setString(2, userName);
			ps.setString(3, password);
			
			int rowAffected = ps.executeUpdate();
			
			if(rowAffected == 1) {
				RequestDispatcher rd = req.getRequestDispatcher("/Login.html");
				rd.forward(req, res); //we are redirecting to another page
			}			
		} catch(Exception e) {
//			e.printStackTrace();
			res.setContentType("text/html");
			out.print("<h3 style='color:red'> Registration failed </h3>");
			RequestDispatcher rd = req.getRequestDispatcher("/Register.html");
			rd.include(req, res); //we are staying on the same page
		}
		
//		out.print("Hello "+name+" Welcome to Vishwaniketan's Portal");		
	}
}
