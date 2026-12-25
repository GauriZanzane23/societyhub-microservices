package com.societyhub;
import java.sql.*;
import java.util.*;

/** SQL identifiers come only from the server's whitelist; values are always bound. */
public class Dao {
  public static List<Map<String, Object>> query(String sql, Object... args) throws SQLException {
    try (var c = Db.get(); var ps = prepare(c, sql, args); var rs = ps.executeQuery()) {
      var rows = new ArrayList<Map<String, Object>>();
      var m = rs.getMetaData();
      while (rs.next()) {
        var row = new LinkedHashMap<String, Object>();
        for (int i = 1; i <= m.getColumnCount(); i++) row.put(m.getColumnLabel(i), rs.getString(i));
        rows.add(row);
      }
      return rows;
    }
  }
  public static int update(String sql, Object... args) throws SQLException {
    try (var c = Db.get(); var ps = prepare(c, sql, args)) { return ps.executeUpdate(); }
  }
  static PreparedStatement prepare(Connection c, String sql, Object[] args) throws SQLException {
    var ps = c.prepareStatement(sql);
    for (int i = 0; i < args.length; i++) ps.setObject(i + 1, args[i]);
    return ps;
  }
}
