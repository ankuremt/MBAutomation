package testcases;

import java.sql.Connection;
import java.sql.ResultSet;

import utils.DBUtils;

public class DBTest {
    public static void main(String[] args) {
    	String dbUrl = "jdbc:mysql://172.25.115.100:3311/property?useSSL=false&serverTimezone=UTC";
        String dbUser = "apptesting_user";
        String dbPassword = "App123Test@r321";

        Connection conn = null;
        ResultSet rs = null;

        try {
            conn = DBUtils.getDBConnection(dbUrl, dbUser, dbPassword);
            String query = "SELECT * FROM tpsbm tt WHERE tt.CREATEDATE >= '2025-08-18' LIMIT 5";
            rs = DBUtils.runQuery(conn, query);

            while (rs != null && rs.next()) {
                System.out.println("Row: " + rs.getString(1)); // example printing first column
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBUtils.close(conn, null, rs);
        }
    }
}

