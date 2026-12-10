package P15_MiniProjek;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DailyFinePolicy implements FinePolicy {
  private int finePerDay;

  public DailyFinePolicy(int finePerDay) {
    this.finePerDay = finePerDay;
  }

  @Override
  public int calculateFine(LocalDate dueDate, LocalDate returnDate) {
    long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
    if (daysLate <= 0) {
      return 0;
    }
    return (int) daysLate * finePerDay;
  }
}
