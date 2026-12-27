package com.societyhub.service;
import org.springframework.stereotype.Service;
import com.societyhub.*;
import com.societyhub.entity.Staff;
import com.societyhub.repository.StaffRepository;
import java.util.Map;

@Service
public class StaffService extends CrudService<Staff> {
  public StaffService(StaffRepository repository) {
    super(repository, Staff::new, "name,job,phone", false, false);
  }
}
