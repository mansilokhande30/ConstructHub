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

@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private static final String DB_URL = "jdbc:mysql://localhost:3306/construct_hub_db";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        
        String cement = request.getParameter("cement");
        String sand = request.getParameter("sand");
        String aggregate = request.getParameter("aggregate");
        String customerName = request.getParameter("customerName");
        String customerPhone = request.getParameter("customerPhone");
        String address = request.getParameter("address");
        String paymentMethod = request.getParameter("payment");
        String transactionId = request.getParameter("transactionId");

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            
            String sql = "INSERT INTO orders (name, phone, cement, sand, aggregate, address, payment_method, transaction_id) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(sql);
            
            pstmt.setString(1, customerName);
            pstmt.setString(2, customerPhone);
            pstmt.setInt(3, Integer.parseInt(cement != null ? cement : "0"));
            pstmt.setInt(4, Integer.parseInt(sand != null ? sand : "0"));
            pstmt.setInt(5, Integer.parseInt(aggregate != null ? aggregate : "0"));
            pstmt.setString(6, address);
            pstmt.setString(7, paymentMethod);
            pstmt.setString(8, transactionId != null ? transactionId : "N/A");
            
            pstmt.executeUpdate();
            response.sendRedirect("success.html");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().write("Database Error: " + e.getMessage());
        } finally {
            try { if (pstmt != null) pstmt.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
}