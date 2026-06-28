package util;

import org.jooq.DSLContext;
import org.jooq.SQLDialect;
import org.jooq.impl.DSL;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBContext implements AutoCloseable {
    public final Connection connection;
    public final DSLContext db;

    public DBContext(Env env) throws SQLException {
        String url      = env.get("DB_URL",      "jdbc:postgresql://localhost:5432/akinator");
        String user     = env.get("DB_USER",     "postgres");
        String password = env.get("DB_PASSWORD", "postgres");

        this.connection = DriverManager.getConnection(url, user, password);
        this.db = DSL.using(connection, SQLDialect.POSTGRES);
    }

    public void close() throws SQLException {
        connection.close();
    }
}
