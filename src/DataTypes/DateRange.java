package DataTypes;

import java.time.LocalDate;

public class DateRange {
    private LocalDate firsDate;
    private LocalDate secondDate;

    public DateRange(LocalDate fD, int nights){
        firsDate = fD;
        secondDate = firsDate.plusDays(nights);
    }
    public LocalDate getFirst(){
        return firsDate;
    }
    public LocalDate getSecond(){
        return secondDate;
    }

}
