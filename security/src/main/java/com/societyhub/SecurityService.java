package com.societyhub;
import jakarta.servlet.annotation.WebServlet;
import java.util.*;

@WebServlet(value = "/api/*", loadOnStartup = 1)
public class SecurityService extends Api {
  public SecurityService() {
    super(Map.of(
        "visitors", new Res("visitors", List.of("resident_id","visitor_name","visit_date","entry_time","purpose","amount","pay_mode"), true, true),
        "parking", new Res("parking", List.of("resident_id","slot_no","vehicle_no"), true, false),
        "staff", new Res("staff", List.of("name","job","phone"), false, false)));
  }
}
