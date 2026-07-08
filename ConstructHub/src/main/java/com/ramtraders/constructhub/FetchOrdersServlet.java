package com.ramtraders.constructhub;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/FetchOrdersServlet")
public class FetchOrdersServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String DB_URL = "jdbc:mysql://localhost:3306/construct_hub_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        StringBuilder json = new StringBuilder("[");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            
            String sql = "SELECT * FROM orders ORDER BY id DESC";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();

            boolean first = true;
            while(rs.next()) {
                if (!first) json.append(",");
                
                json.append("{")
                    .append("\"id\":\"").append(rs.getInt("id")).append("\",")
                    .append("\"name\":\"").append(rs.getString("name")).append("\",")
                    .append("\"phone\":\"").append(rs.getString("phone")).append("\",")
                    .append("\"cement\":\"").append(rs.getInt("cement")).append("\",")
                    .append("\"sand\":\"").append(rs.getInt("sand")).append("\",")
                    .append("\"aggregate\":\"").append(rs.getInt("aggregate")).append("\",")
                    .append("\"address\":\"").append(rs.getString("address")).append("\",")
                    .append("\"payment\":\"").append(rs.getString("payment_method")).append("\",")
                    .append("\"transactionId\":\"").append(rs.getString("transaction_id") != null ? rs.getString("transaction_id") : "N/A").append("\"")
                    .append("}");
                first = false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) {}
            try { if (pstmt != null) pstmt.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }

        json.append("]");
        response.getWriter().write(json.toString());
    }
}