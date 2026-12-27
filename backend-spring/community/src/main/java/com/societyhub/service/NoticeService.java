package com.societyhub.service;
import org.springframework.stereotype.Service;
import com.societyhub.*;
import com.societyhub.entity.Notice;
import com.societyhub.repository.NoticeRepository;
import java.util.Map;

@Service
public class NoticeService extends CrudService<Notice> {
  public NoticeService(NoticeRepository repository) {
    super(repository, Notice::new, "title,body", false, false);
  }
}
