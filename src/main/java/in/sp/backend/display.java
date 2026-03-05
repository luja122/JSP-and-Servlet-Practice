package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/display")
public class display extends HttpServlet {
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	PrintWriter out = resp.getWriter();
try {

	Class.forName("com.mysql.cj.jdbc.Driver"); 
	 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/new_db","root","1234");
	 PreparedStatement ps = con.prepareStatement("Select * from register"); 
	ResultSet rs = ps.executeQuery();
	while(rs.next()){
		resp.setContentType("Text/html");
		   out.println("<h3>Id=" + rs.getInt("id") + 
	                " | Name=" + rs.getString("username") +
	                " | Email=" + rs.getString("email") +
	                " | Gender=" + rs.getString("gender") +
	                " | City=" + rs.getString("city") +
	                "</h3>");
		   RequestDispatcher rd = req.getRequestDispatcher("/register.jsp"); 
		   rd.include(req, resp);
	}
	
} catch (Exception e) {
out.print(e.getMessage());
}
	
}
}
