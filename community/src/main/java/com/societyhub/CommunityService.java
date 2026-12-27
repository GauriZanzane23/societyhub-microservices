package com.societyhub;
import jakarta.servlet.annotation.WebServlet;
import java.util.*;

@WebServlet(value = "/api/*", loadOnStartup = 1)
public class CommunityService extends Api {
  public CommunityService() {
    super(Map.of(
        "bookings", new Res("bookings", List.of("resident_id","facility","booking_date","slot"), true, true),
        "notices", new Res("notices", List.of("title","body"), false, false),
        "events", new Res("events", List.of("title","event_date","venue"), false, false),
        "complaints", new Res("complaints", List.of("resident_id","title","details","status"), true, true)));
  }
}
