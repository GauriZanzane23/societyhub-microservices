package com.societyhub.controller;
import org.springframework.web.bind.annotation.*;
import com.societyhub.CrudController;
import com.societyhub.entity.User;
import com.societyhub.service.ResidentService;

@RestController
@RequestMapping("/api/residents")
public class ResidentController extends CrudController<User> {
  public ResidentController(ResidentService service) { super(service); }
}
