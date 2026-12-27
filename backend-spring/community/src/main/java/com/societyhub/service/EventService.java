package com.societyhub.service;
import org.springframework.stereotype.Service;
import com.societyhub.*;
import com.societyhub.entity.Event;
import com.societyhub.repository.EventRepository;
import java.util.Map;

@Service
public class EventService extends CrudService<Event> {
  public EventService(EventRepository repository) {
    super(repository, Event::new, "title,event_date,venue", false, false);
  }
}
