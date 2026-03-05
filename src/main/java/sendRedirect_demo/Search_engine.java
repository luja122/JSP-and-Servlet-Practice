package sendRedirect_demo;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/search_engine")
public class Search_engine extends HttpServlet{
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	String googlesearch= req.getParameter("search");
	resp.sendRedirect("https://www.google.com/search?q="+googlesearch);
//resp.sendRedirect("https://www.google.com/Search_engine?q="+googlesearch);	
}
}
