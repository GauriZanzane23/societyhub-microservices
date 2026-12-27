package com.societyhub.controller;
import org.springframework.web.bind.annotation.*;
import com.societyhub.CrudController;
import com.societyhub.entity.Notice;
import com.societyhub.service.NoticeService;

@RestController
@RequestMapping("/api/notices")
public class NoticeController extends CrudController<Notice> {
  public NoticeController(NoticeService service) { super(service); }
}
