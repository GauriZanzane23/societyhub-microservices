package com.societyhub.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "dues")
public class Due {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
  private Integer residentId;
  private String type, status;
  private BigDecimal amount;
  @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) private LocalDate dueDate;
  @PrePersist void defaults() { if (status == null) status = "Unpaid"; }

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public Integer getResidentId() { return residentId; }
  public void setResidentId(Integer residentId) { this.residentId = residentId; }
  public String getType() { return type; }
  public void setType(String type) { this.type = type; }
  public String getStatus() { return status; }
  public void setStatus(String status) { this.status = status; }
  public BigDecimal getAmount() { return amount; }
  public void setAmount(BigDecimal amount) { this.amount = amount; }
  public LocalDate getDueDate() { return dueDate; }
  public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}
