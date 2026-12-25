USE societyhub_app;
ALTER TABLE visitors MODIFY resident_id INT NULL,
  ADD entry_time TIME, ADD amount DECIMAL(10,2), ADD pay_mode VARCHAR(20);
