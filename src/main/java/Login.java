import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Login extends HttpServlet{

	protected void doGet(HttpServletRequest req, HttpServletResponse res) 
			throws IOException, ServletException {
		
		PrintWriter out = res.getWriter();
		out.print("Hey...this is Btech 3rd year");
	}
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
			throws IOException, ServletException{
		String userName = req.getParameter("userName");
		String password = req.getParameter("password");
		
		res.getWriter().print(userName + " " + password);
	}
}
