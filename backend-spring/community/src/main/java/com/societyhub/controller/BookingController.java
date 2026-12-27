package com.societyhub.controller;
import org.springframework.web.bind.annotation.*;
import com.societyhub.CrudController;
import com.societyhub.entity.Booking;
import com.societyhub.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController extends CrudController<Booking> {
  public BookingController(BookingService service) { super(service); }
}
