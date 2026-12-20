package com.a2z.servlet;



import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import com.a2z.bean.Student;
import com.a2z.dao.DisplayAllStudentsDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/view_student")
public class ViewServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
		try {
			List<Student> list = new DisplayAllStudentsDAO().showAllStudent();
			
			req.setAttribute("list", list);
			
			RequestDispatcher rs = req.getRequestDispatcher("display_record.jsp");
			rs.forward(req, resp);
		} 
		catch (ClassNotFoundException e)
		{
			e.printStackTrace();
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	

}
