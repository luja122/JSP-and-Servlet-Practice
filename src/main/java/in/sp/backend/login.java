package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;
@WebServlet("/login")
public class login extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	PrintWriter out = resp.getWriter();
	String email = req.getParameter("email"); 
	String pass = req.getParameter("password");
try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/new_db","root","1234"); 
	String sql = "Select * from users where email=? AND password=?";
	PreparedStatement ps = con.prepareStatement(sql);
	ps.setString(1, email); 
	ps.setString(2, pass);
	ResultSet rs = ps.executeQuery();
	if(rs.next()){
		String name ="Luja maharajan";
		HttpSession session = req.getSession(); 
		session.setAttribute("session_name",name);
		RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp"); 
		rd.forward(req, resp);
	}else {
		resp.setContentType("Text/html");
		out.println("<h3 style='color:red'>Email and Password Didn't match</h3>");
		RequestDispatcher rd = req.getRequestDispatcher("/index.html"); 
		rd.include(req, resp); 
	}
}catch (Exception e) {
	resp.setContentType("Text/html");
	out.println("<h3 style='color:red'>"+e.getMessage()+"</h3>");
	RequestDispatcher rd = req.getRequestDispatcher("/index.html"); 
	rd.include(req, resp); 
}
}
}
