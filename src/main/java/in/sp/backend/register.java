package in.sp.backend;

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
public class register extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
		String name= req.getParameter("name"); 
		String email= req.getParameter("email"); 
		String password= req.getParameter("password"); 
		String gender= req.getParameter("gender"); 
		String city= req.getParameter("city"); 
		PrintWriter out = resp.getWriter();
		try {
			 Class.forName("com.mysql.cj.jdbc.Driver");
			 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/new_db","root","1234");
			 String sql ="INSERT INTO register (username,email,password_hash,gender,city) VALUES (?,?,?,?,?)";
			 PreparedStatement ps = con.prepareStatement(sql);
			 ps.setString(1, name); 
			 ps.setString(2, email); 
			 ps.setString(3, password); 
			 ps.setString(4, gender); 
			 ps.setString(5, city); 
			int i = ps.executeUpdate();
			 if(i>0) {
				resp.setContentType("Text/html");
				out.println("<h1 style ='color:green'> Data Inserted sucessfully</h1>");
RequestDispatcher rd = req.getRequestDispatcher("/register.jsp");	
rd.include(req, resp);
			 }else {
				 resp.setContentType("Text/register.jsp");
					out.println("<h1 style ='color:red'> Data  Insertion unsucessfully</h1>");
	RequestDispatcher rd = req.getRequestDispatcher("/register.jsp");	
	rd.include(req, resp);
			 }		 
		}catch (Exception e) {
	e.printStackTrace();
    out.println("<h1 style='color:red'>Error: " + e.getMessage() + "</h1>");
		}
	
	}

}
