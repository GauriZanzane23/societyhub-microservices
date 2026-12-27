package com.societyhub.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "complaints")
public class Complaint {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
  private Integer residentId;
  private String title, details, status;
  @PrePersist void defaults() { if (status == null) status = "Open"; }

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public Integer getResidentId() { return residentId; }
  public void setResidentId(Integer residentId) { this.residentId = residentId; }
  public String getTitle() { return title; }
  public void setTitle(String title) { this.title = title; }
  public String getDetails() { return details; }
  public void setDetails(String details) { this.details = details; }
  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }
}
