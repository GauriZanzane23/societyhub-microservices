package com.societyhub.controller;
import org.springframework.web.bind.annotation.*;
import com.societyhub.CrudController;
import com.societyhub.entity.Parking;
import com.societyhub.service.ParkingService;

@RestController
@RequestMapping("/api/parking")
public class ParkingController extends CrudController<Parking> {
  public ParkingController(ParkingService service) { super(service); }
}
