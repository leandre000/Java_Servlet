package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL="jdbc:postgresql://localhost:5432/student_db";
    private static final String USER = "postgres";
    private static final String PASS = "postgres";
    public static Connection getConnection() throws SQLException {
        try{
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL,USER,PASS);
        }catch(ClassNotFoundException e){
            throw new SQLException("PostgreSQL JDBC Driver not found.", e);
        }
    }
}
