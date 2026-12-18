package com.a2z.servlet;

import java.io.IOException;

import com.a2z.bean.Student;
import com.a2z.dao.AddStudentDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/add_stud")
public class AddStudentServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
		Student s = new Student();
		s.setId(Integer.parseInt(req.getParameter("sid")));
		s.setName(req.getParameter("sname"));
		s.setEmail(req.getParameter("semail"));
		s.setCourse(req.getParameter("scourse"));
		
		Integer i = new AddStudentDAO().addStudentData(s);
		
		if(i>0) {
			req.setAttribute("msg", "Student successfully register in database");
			RequestDispatcher rd = req.getRequestDispatcher("register_student.jsp");
			rd.forward(req, resp);			
		}else {
			req.setAttribute("msg", "Student not register in database");
			RequestDispatcher rd = req.getRequestDispatcher("error.jsp");
			rd.forward(req, resp);
		}
		
	}
	
}
