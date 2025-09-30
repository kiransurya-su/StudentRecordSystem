package com.example.servlets;

import com.example.util.DBUtil;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

@WebServlet("/deleteStudent")
public class DeleteStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int rollNo = Integer.parseInt(request.getParameter("roll_no"));
        response.setContentType("text/html");

        try (Connection con = DBUtil.getConnection()) {
            String sql = "DELETE FROM students WHERE roll_no=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, rollNo);

            PrintWriter out = response.getWriter();
            int result = ps.executeUpdate();
            if (result > 0) out.println("<h3>✅ Student Deleted Successfully!</h3>");
            else out.println("<h3>❌ Roll No not found!</h3>");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
