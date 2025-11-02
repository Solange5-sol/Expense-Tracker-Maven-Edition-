package org.example.util;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class DBUtil {
    private static final BasicDataSource datasource = new BasicDataSource();

    static {
        datasource.setUrl(config.get("db.url"));
        datasource.setUsername(config.get("db.user"));
        datasource.setPassword(config.get("db.password"));

        datasource.setDriverClassName("org.postgresql.Driver");
        datasource.setMinIdle(2);
        datasource.setMaxIdle(5);
        datasource.setMaxTotal(10);
    }

    public static Connection getConnection() throws SQLException {
        return datasource.getConnection();
    }
}