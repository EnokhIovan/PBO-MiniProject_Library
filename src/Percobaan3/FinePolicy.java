package Percobaan3;

import java.time.LocalDate;

public interface FinePolicy {
  int calculateFine(LocalDate dueDate, LocalDate returnDate);
}