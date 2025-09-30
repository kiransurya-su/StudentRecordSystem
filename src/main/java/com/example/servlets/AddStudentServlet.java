package com.example.servlets;

import com.example.util.DBUtil;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int rollNo = Integer.parseInt(request.getParameter("roll_no"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String dept = request.getParameter("department");
        String phone = request.getParameter("phone");
        String dob = request.getParameter("dob");

        response.setContentType("text/html");

        try (Connection con = DBUtil.getConnection()) {
            String sql = "INSERT INTO students (roll_no, name, email, department, phone, dob) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, rollNo);
            ps.setString(2, name);
            ps.setString(3, email);
            ps.setString(4, dept);
            ps.setString(5, phone);
            ps.setDate(6, java.sql.Date.valueOf(dob));

            PrintWriter out = response.getWriter();
            int result = ps.executeUpdate();
            if (result > 0) out.println("<h3>✅ Student Added Successfully!</h3>");
            else out.println("<h3>❌ Failed to Add Student</h3>");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
