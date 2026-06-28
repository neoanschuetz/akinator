package util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.Statement;

public class DatabaseInitializer {
    private static final String[] SQL_FILES = {
        "sql/001_schema.sql",
        "sql/003_traits.sql",
        "sql/002_seed.sql"
    };

    public static void initializeDatabase(Connection connection) throws Exception {
        System.out.println("Initializing database...");

        for (String sqlFile : SQL_FILES) {
            executeSqlFile(connection, sqlFile);
        }

        System.out.println("Database initialization complete!");
    }

    private static void executeSqlFile(Connection connection, String filePath) throws Exception {
        String sql = readSqlFile(filePath);
        if (sql == null || sql.trim().isEmpty()) {
            return;
        }

        // Split by semicolons and execute each statement
        String[] statements = sql.split(";");
        try (Statement stmt = connection.createStatement()) {
            for (String statement : statements) {
                String trimmed = statement.trim();
                if (!trimmed.isEmpty()) {
                    try {
                        stmt.execute(trimmed);
                    } catch (Exception e) {
                        System.err.println("Error executing statement from " + filePath + ": " + e.getMessage());
                        // Continue with next statement
                    }
                }
            }
        }
        System.out.println("Executed: " + filePath);
    }

    private static String readSqlFile(String filePath) throws IOException {
        StringBuilder sql = new StringBuilder();
        try (InputStreamReader isr = new InputStreamReader(
                DatabaseInitializer.class.getClassLoader().getResourceAsStream(filePath));
             BufferedReader reader = new BufferedReader(isr)) {

            String line;
            while ((line = reader.readLine()) != null) {
                sql.append(line).append("\n");
            }
        } catch (NullPointerException e) {
            System.err.println("SQL file not found: " + filePath);
            return null;
        }
        return sql.toString();
    }
}
