CREATE TABLE IF NOT EXISTS societyhub_community.bookings(id INT AUTO_INCREMENT PRIMARY KEY, resident_id INT NOT NULL,
  facility VARCHAR(40) NOT NULL, booking_date DATE NOT NULL, slot VARCHAR(30) NOT NULL, UNIQUE(facility, booking_date, slot));
