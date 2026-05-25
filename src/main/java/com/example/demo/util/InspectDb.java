package com.example.demo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class InspectDb {
    public static void main(String[] args) throws Exception {
        String url = "jdbc:sqlite:./data/polizas.db";
        try (Connection conn = DriverManager.getConnection(url)) {
            try (Statement st = conn.createStatement()) {
                System.out.println("PRAGMA table_info(polizas):");
                try (ResultSet rs = st.executeQuery("PRAGMA table_info(polizas);")) {
                    while (rs.next()) {
                        int cid = rs.getInt("cid");
                        String name = rs.getString("name");
                        String type = rs.getString("type");
                        int notnull = rs.getInt("notnull");
                        String dflt = rs.getString("dflt_value");
                        int pk = rs.getInt("pk");
                        System.out.printf("cid=%d name=%s type=%s notnull=%d dflt=%s pk=%d%n", cid, name, type, notnull,
                                dflt, pk);
                    }
                }
            }
        }
    }
}
