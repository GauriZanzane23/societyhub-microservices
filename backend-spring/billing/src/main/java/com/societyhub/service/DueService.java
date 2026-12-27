package com.societyhub.service;
import org.springframework.stereotype.Service;
import com.societyhub.*;
import com.societyhub.entity.Due;
import com.societyhub.repository.DueRepository;
import java.util.Map;

@Service
public class DueService extends CrudService<Due> {
  public DueService(DueRepository repository) {
    super(repository, Due::new, "resident_id,type,amount,due_date,status", true, false);
  }
}
