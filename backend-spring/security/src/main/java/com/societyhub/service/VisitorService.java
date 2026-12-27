package com.societyhub.service;
import org.springframework.stereotype.Service;
import com.societyhub.*;
import com.societyhub.entity.Visitor;
import com.societyhub.repository.VisitorRepository;
import java.util.Map;

@Service
public class VisitorService extends CrudService<Visitor> {
  public VisitorService(VisitorRepository repository) {
    super(repository, Visitor::new, "resident_id,visitor_name,visit_date,entry_time,purpose,amount,pay_mode", true, true);
  }
}
