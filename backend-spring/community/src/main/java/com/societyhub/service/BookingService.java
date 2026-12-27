package com.societyhub.service;
import org.springframework.stereotype.Service;
import com.societyhub.*;
import com.societyhub.entity.Booking;
import com.societyhub.repository.BookingRepository;
import java.util.Map;

@Service
public class BookingService extends CrudService<Booking> {
  public BookingService(BookingRepository repository) {
    super(repository, Booking::new, "resident_id,facility,booking_date,slot", true, true);
  }
}
