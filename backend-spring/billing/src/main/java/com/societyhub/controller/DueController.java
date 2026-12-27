package com.societyhub.controller;
import org.springframework.web.bind.annotation.*;
import com.societyhub.CrudController;
import com.societyhub.entity.Due;
import com.societyhub.service.DueService;

@RestController
@RequestMapping("/api/dues")
public class DueController extends CrudController<Due> {
  public DueController(DueService service) { super(service); }
}
