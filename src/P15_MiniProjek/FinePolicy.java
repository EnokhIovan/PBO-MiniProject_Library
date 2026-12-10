package P15_MiniProjek;

import java.time.LocalDate;

public interface FinePolicy {
  int calculateFine(LocalDate dueDate, LocalDate returnDate);
}
