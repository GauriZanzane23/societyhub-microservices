package com.societyhub.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "staff")
public class Staff {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
  private String name, job, phone;

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getJob() { return job; }
  public void setJob(String job) { this.job = job; }
  public String getPhone() { return phone; }
  public void setPhone(String phone) { this.phone = phone; }
}
