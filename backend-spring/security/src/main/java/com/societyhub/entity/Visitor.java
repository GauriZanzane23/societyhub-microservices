package com.societyhub.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "visitors")
public class Visitor {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
  private Integer residentId;
  private String visitorName, purpose, payMode;
  private BigDecimal amount;
  @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) private LocalDate visitDate;
  @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.TIME) private LocalTime entryTime;

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public Integer getResidentId() { return residentId; }
  public void setResidentId(Integer residentId) { this.residentId = residentId; }
  public String getVisitorName() { return visitorName; }
  public void setVisitorName(String visitorName) { this.visitorName = visitorName; }
  public String getPurpose() { return purpose; }
  public void setPurpose(String purpose) { this.purpose = purpose; }
  public String getPayMode() { return payMode; }
  public void setPayMode(String payMode) { this.payMode = payMode; }
  public BigDecimal getAmount() { return amount; }
  public void setAmount(BigDecimal amount) { this.amount = amount; }
  public LocalDate getVisitDate() { return visitDate; }
  public void setVisitDate(LocalDate visitDate) { this.visitDate = visitDate; }
  public LocalTime getEntryTime() { return entryTime; }
  public void setEntryTime(LocalTime entryTime) { this.entryTime = entryTime; }
}
