package com.board.controller;

import com.board.util.DBConnection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

// DB가 정상적으로 연결됐는지 확인하는 클래스
@WebServlet("/db-test")
public class DBTestServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        response.setContentType(
            "text/plain; charset=UTF-8"
        );

        String sql =
            "SELECT USER, " +
            "SYS_CONTEXT('USERENV', 'SERVICE_NAME') " +
            "FROM dual";

        try (
	    // getConnetcion() 메서드로 DB 연결
            Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt =
                conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery()
        ) {

            if (rs.next()) {
                response.getWriter().println(
                    "Oracle JDBC Connection Success!"
                );

                response.getWriter().println(
                    "DB User: " + rs.getString(1)
                );

                response.getWriter().println(
                    "Service: " + rs.getString(2)
                );
            }

        } catch (SQLException e) {

            getServletContext().log(
                "Oracle JDBC connection failed.", e
            );

            response.setStatus(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            response.getWriter().println(
                "DB connection failed. Check Tomcat logs."
            );
        }
    }
}
