package com.societyhub.controller;
import org.springframework.web.bind.annotation.*;
import com.societyhub.CrudController;
import com.societyhub.entity.Visitor;
import com.societyhub.service.VisitorService;

@RestController
@RequestMapping("/api/visitors")
public class VisitorController extends CrudController<Visitor> {
  public VisitorController(VisitorService service) { super(service); }
}
