package com.societyhub.service;
import org.springframework.stereotype.Service;
import com.societyhub.*;
import com.societyhub.entity.Parking;
import com.societyhub.repository.ParkingRepository;
import java.util.Map;

@Service
public class ParkingService extends CrudService<Parking> {
  public ParkingService(ParkingRepository repository) {
    super(repository, Parking::new, "resident_id,slot_no,vehicle_no", true, false);
  }
}
