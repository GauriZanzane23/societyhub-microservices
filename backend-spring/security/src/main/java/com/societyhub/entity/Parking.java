package com.societyhub.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "parking")
public class Parking {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Integer id;
  private Integer residentId;
  private String slotNo, vehicleNo;

  public Integer getId() { return id; }
  public void setId(Integer id) { this.id = id; }
  public Integer getResidentId() { return residentId; }
  public void setResidentId(Integer residentId) { this.residentId = residentId; }
  public String getSlotNo() { return slotNo; }
  public void setSlotNo(String slotNo) { this.slotNo = slotNo; }
  public String getVehicleNo() { return vehicleNo; }
  public void setVehicleNo(String vehicleNo) { this.vehicleNo = vehicleNo; }
}
