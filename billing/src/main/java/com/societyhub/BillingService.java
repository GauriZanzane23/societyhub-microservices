package com.societyhub;
import jakarta.servlet.annotation.WebServlet;
import java.util.*;

@WebServlet(value = "/api/*", loadOnStartup = 1)
public class BillingService extends Api {
  public BillingService() {
    super(Map.of(
        "dues", new Res("dues", List.of("resident_id","type","amount","due_date","status"), true, false)));
  }
}
