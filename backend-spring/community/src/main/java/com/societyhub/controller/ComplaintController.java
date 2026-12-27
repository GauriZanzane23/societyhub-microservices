package com.societyhub.controller;
import org.springframework.web.bind.annotation.*;
import com.societyhub.CrudController;
import com.societyhub.entity.Complaint;
import com.societyhub.service.ComplaintService;

@RestController
@RequestMapping("/api/complaints")
public class ComplaintController extends CrudController<Complaint> {
  public ComplaintController(ComplaintService service) { super(service); }
}
