package com.university.servlet;

import com.university.dao.StudentDAO;
import com.university.model.Student;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private StudentDAO studentDAO = new StudentDAO();
    private Gson gson = new Gson();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        String action = request.getParameter("action");
        
        if ("getAll".equals(action)) {
            List<Student> students = studentDAO.getAllStudents();
            out.print(gson.toJson(students));
        } else if ("getById".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            Student student = studentDAO.getStudentById(id);
            out.print(gson.toJson(student));
        }
        
        out.flush();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            Student student = new Student();
            student.setFirstName(request.getParameter("firstName"));
            student.setLastName(request.getParameter("lastName"));
            student.setEmail(request.getParameter("email"));
            student.setPhone(request.getParameter("phone"));
            student.setDepartment(request.getParameter("department"));
            student.setEnrollmentDate(request.getParameter("enrollmentDate"));
            student.setProfileImage(request.getParameter("profileImage"));
            
            boolean success = studentDAO.addStudent(student);
            response.getWriter().print(gson.toJson(new Result(success)));
        } else if ("update".equals(action)) {
            Student student = new Student();
            student.setStudentId(Integer.parseInt(request.getParameter("studentId")));
            student.setFirstName(request.getParameter("firstName"));
            student.setLastName(request.getParameter("lastName"));
            student.setEmail(request.getParameter("email"));
            student.setPhone(request.getParameter("phone"));
            student.setDepartment(request.getParameter("department"));
            student.setEnrollmentDate(request.getParameter("enrollmentDate"));
            student.setProfileImage(request.getParameter("profileImage"));
            
            boolean success = studentDAO.updateStudent(student);
            response.getWriter().print(gson.toJson(new Result(success)));
        }
    }
    
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        int id = Integer.parseInt(request.getParameter("id"));
        boolean success = studentDAO.deleteStudent(id);
        response.getWriter().print(gson.toJson(new Result(success)));
    }
    
    private class Result {
        boolean success;
        
        public Result(boolean success) {
            this.success = success;
        }
    }
}
