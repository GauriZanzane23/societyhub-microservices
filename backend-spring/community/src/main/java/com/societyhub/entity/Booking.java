package com.societyhub.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "bookings")
public class Booking {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
  private Integer residentId;
  private String facility, slot;
  @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) private LocalDate bookingDate;

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public Integer getResidentId() { return residentId; }
  public void setResidentId(Integer residentId) { this.residentId = residentId; }
  public String getFacility() { return facility; }
  public void setFacility(String facility) { this.facility = facility; }
  public String getSlot() { return slot; }
  public void setSlot(String slot) { this.slot = slot; }
  public LocalDate getBookingDate() { return bookingDate; }
  public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }
}
