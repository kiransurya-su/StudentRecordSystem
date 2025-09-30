<%@ page import="java.sql.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>View Students</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<h2>All Students</h2>

<div class="table-container">
    <table>
        <thead>
            <tr>
                <th>Roll No</th>
                <th>Name</th>
                <th>Email</th>
                <th>Department</th>
                <th>Phone</th>
                <th>DOB</th>
            </tr>
        </thead>
        <tbody>
        <%
            // JDBC Connection
            String url = "jdbc:mysql://localhost:3306/student_db"; // change DB name
            String user = "root";  // your MySQL username
            String pass = "admin"; // your MySQL password

            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                Connection con = DriverManager.getConnection(url, user, pass);
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM students");

                while(rs.next()) {
        %>
            <tr>
                <td><%= rs.getInt("roll_no") %></td>
                <td><%= rs.getString("name") %></td>
                <td><%= rs.getString("email") %></td>
                <td><%= rs.getString("department") %></td>
                <td><%= rs.getString("phone") %></td>
                <td><%= rs.getDate("dob") %></td>
            </tr>
        <%
                }
                rs.close();
                st.close();
                con.close();
            } catch(Exception e) {
                out.println("<tr><td colspan='6' style='color:red'>Error: " + e.getMessage() + "</td></tr>");
            }
        %>
        </tbody>
    </table>
</div>

<a href="index.html">Back to Home</a>
</body>
</html>
