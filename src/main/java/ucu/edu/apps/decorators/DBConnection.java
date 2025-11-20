package ucu.edu.apps.decorators;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import lombok.SneakyThrows;

public class DBConnection {

    private Connection connection;

    private static DBConnection dbConnection;

    @SneakyThrows
    public DBConnection() {
        this.connection = DriverManager
            .getConnection("jdbc:D:/UKU/lessons/OOP/dbeaver+doker/lab10/cache.db");
    }


    @SneakyThrows
    public String getParsedDocument(String path){
        // Use try-with-resources for PreparedStatement and ResultSet
        try (PreparedStatement statement = connection.prepareStatement("SELECT parsed FROM documents WHERE Path = ?")) {
            statement.setString(1, path);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getString("parsed");
                }
            }
        }
        return null; // Return null if not found
    }

    @SneakyThrows
    public void createDocument(String gcsPath, String parse){
        // Use try-with-resources for PreparedStatement
        try (PreparedStatement preparedStatement = connection.prepareStatement(
                "INSERT INTO documents (Path, parsed) VALUES (?, ?)")) {
            preparedStatement.setString(1, gcsPath);
            preparedStatement.setString(2, parse);
            preparedStatement.executeUpdate();
        }
        // Note: The original DBConnection constructor is unsafe as it ignores the passed connection.
        // It should be refactored to use a static block or a connection pool, but
        // the resource closing is the most critical fix here.
    }

    public static DBConnection getInstance(){
        if (dbConnection == null){
            dbConnection = new DBConnection();
        }
        return dbConnection;
    }

}
