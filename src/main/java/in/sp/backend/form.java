package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/form")
public class form extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String Name =req.getParameter("name");
		String Password = req.getParameter("password"); 
		String email=req.getParameter("email"); 
		System.out.println("Name= "+Name);
		System.out.println("Password= "+Password);
		System.out.println("Email="+email);
		PrintWriter out = resp.getWriter();
		out.println("Name: "+Name);
		out.println("Password: "+Password);
		out.println("Email: "+email);
	}


}
