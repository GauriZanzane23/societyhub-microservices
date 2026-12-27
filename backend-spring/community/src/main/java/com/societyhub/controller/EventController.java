package com.societyhub.controller;
import org.springframework.web.bind.annotation.*;
import com.societyhub.CrudController;
import com.societyhub.entity.Event;
import com.societyhub.service.EventService;

@RestController
@RequestMapping("/api/events")
public class EventController extends CrudController<Event> {
  public EventController(EventService service) { super(service); }
}
