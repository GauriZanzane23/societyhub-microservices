package com.societyhub.controller;
import org.springframework.web.bind.annotation.*;
import com.societyhub.CrudController;
import com.societyhub.entity.Staff;
import com.societyhub.service.StaffService;

@RestController
@RequestMapping("/api/staff")
public class StaffController extends CrudController<Staff> {
  public StaffController(StaffService service) { super(service); }
}
