package in.sp.backend;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/login")
public class login extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
String my_name = req.getParameter("name").trim().replace(" ","");
String my_pass= req.getParameter("password").trim().toLowerCase(); 
PrintWriter out = resp.getWriter(); 
if(my_name.equalsIgnoreCase("lujamaharajan")&& my_pass.contains("mhrznluj@2")) {
	req.setAttribute("name","Luja Maharjan");
	RequestDispatcher rd = req.getRequestDispatcher("/profile.jsp"); 
	rd.forward(req, resp); 
}else {
resp.setContentType("text/html");
	out.println("<h3 style ='color:red'>Error! Name and Password didn't match please, Try Again</h3>");
	RequestDispatcher rd = req.getRequestDispatcher("/login.html");
	rd.include(req, resp);
}
}
}
