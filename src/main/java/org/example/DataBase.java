package org.example;
import java.sql.*;

public class DataBase {

    String url = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=UniversityDB;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    String user = "sa"; // Your SQL Server username
    String password = "your_password";

    String query = "SELECT id, username FROM users WHERE id = ?";
}
