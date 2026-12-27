package com.societyhub.service;
import org.springframework.stereotype.Service;
import com.societyhub.*;
import com.societyhub.entity.Complaint;
import com.societyhub.repository.ComplaintRepository;
import java.util.Map;

@Service
public class ComplaintService extends CrudService<Complaint> {
  public ComplaintService(ComplaintRepository repository) {
    super(repository, Complaint::new, "resident_id,title,details,status", true, true);
  }
}
