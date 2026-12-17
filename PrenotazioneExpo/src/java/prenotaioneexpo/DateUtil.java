package prenotaioneexpo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    static LocalDateTime parse(String s) {
        return LocalDateTime.parse(s, FMT);
    }

    static boolean overlap(String startA, String endA,
                           String startB, String endB) {

        LocalDateTime aStart = parse(startA);
        LocalDateTime aEnd = parse(endA);

        LocalDateTime bStart = parse(startB);
        LocalDateTime bEnd = parse(endB);

        return aStart.isBefore(bEnd)
                && bStart.isBefore(aEnd);
    }
}