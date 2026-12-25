package com.societyhub;
import java.sql.*;

public class Db {
  static String name; // set by the running service; each WAR has its own copy
  public static Connection get() throws SQLException {
    try { Class.forName("com.mysql.cj.jdbc.Driver"); } catch (ClassNotFoundException e) { throw new SQLException(e); }
    return DriverManager.getConnection("jdbc:mysql://localhost:3306/societyhub_" + name, "root", Config.get("db.password"));
  }
}
