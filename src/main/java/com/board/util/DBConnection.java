package com.board.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        System.getenv("DB_URL");

    private static final String USER =
        System.getenv("DB_USER");

    private static final String PASSWORD =
        System.getenv("DB_PASSWORD");

    public static Connection getConnection()
            throws SQLException {

        if (URL == null || USER == null || PASSWORD == null) {
            throw new SQLException(
                "[ERR] DB 환경변수 오류 ==> /etc/vi-only-webapp/db.env"
	    );
    	}

    	// Oracle JDBC Driver 명시적 로딩
    	try {
            Class.forName("oracle.jdbc.OracleDriver");
    	} catch (ClassNotFoundException e) {
            throw new SQLException(
                "[ERR] Oracle JDBC Driver를 찾을 수 없습니다.", e
            );
        }

        return DriverManager.getConnection(
            URL,
            USER,
            PASSWORD
        );
    }
}
