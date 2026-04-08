package com.wzj.infrastructure.database;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class SqlExecutor {

    private static final Logger logger = LoggerFactory.getLogger(SqlExecutor.class);

    public static void main(String[] args) {
        if (args.length < 2) {
            logger.error("Usage: java SqlExecutor <jdbcUrl> <sqlDirectory>");
            System.exit(1);
        }

        String jdbcUrl = args[0];
        String sqlDirectory = args[1];

        try (Connection connection = DriverManager.getConnection(jdbcUrl)) {
            logger.info("Connected to database: {}", jdbcUrl);
            executeSqlFiles(connection, Paths.get(sqlDirectory));
            logger.info("SQL execution completed successfully");
        } catch (SQLException | IOException e) {
            logger.error("Error executing SQL scripts", e);
            System.exit(1);
        }
    }

    private static void executeSqlFiles(Connection connection, Path directory) throws IOException, SQLException {
        List<Path> sqlFiles = Files.walk(directory)
                .filter(path -> path.toString().endsWith(".sql"))
                .sorted()
                .toList();

        logger.info("Found {} SQL files in directory: {}", sqlFiles.size(), directory);

        for (Path sqlFile : sqlFiles) {
            logger.info("Executing SQL file: {}", sqlFile);
            executeSqlFile(connection, sqlFile);
        }
    }

    private static void executeSqlFile(Connection connection, Path sqlFile) throws IOException, SQLException {
        String sqlContent = Files.readString(sqlFile);
        String[] statements = sqlContent.split(";(?=\\s*$|\\s*--|\\s*/\\*|$)");

        try (Statement statement = connection.createStatement()) {
            for (String stmt : statements) {
                String trimmedStmt = stmt.trim();
                if (!trimmedStmt.isEmpty() && !trimmedStmt.startsWith("--")) {
                    try {
                        statement.execute(trimmedStmt);
                        logger.debug("Executed statement: {}", trimmedStmt.substring(0, Math.min(100, trimmedStmt.length())));
                    } catch (SQLException e) {
                        logger.warn("Error executing statement: {}", e.getMessage());
                        // Continue executing other statements
                    }
                }
            }
        }
    }
}
