package com.societyhub;
import java.sql.SQLException;
import java.util.*;
import javax.sql.DataSource;
import org.springframework.stereotype.Repository;

/** DAO written with plain JDBC. */
@Repository
public class ReportDao {
  private final DataSource source;
  ReportDao(DataSource source) { this.source = source; }

  List<String> totals() throws SQLException {
    var sql = "SELECT status, COUNT(*), SUM(amount) FROM dues GROUP BY status";
    try (var con = source.getConnection(); var ps = con.prepareStatement(sql); var rs = ps.executeQuery()) {
      var lines = new ArrayList<String>();
      while (rs.next()) lines.add(rs.getString(1) + ": " + rs.getInt(2) + " bills, total " + rs.getBigDecimal(3));
      return lines;
    }
  }
}
