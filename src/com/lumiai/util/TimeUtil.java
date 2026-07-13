package com.lumiai.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/** Formats timestamps the way chat apps usually do: "10:30 AM", "Yesterday", "3 days ago". */
public final class TimeUtil {

    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("hh:mm a");

    private TimeUtil() {
    }

    public static String relative(LocalDateTime dt) {
        LocalDate today = LocalDate.now();
        LocalDate date = dt.toLocalDate();
        long daysBetween = ChronoUnit.DAYS.between(date, today);

        if (daysBetween <= 0) {
            return dt.format(TIME_FORMAT);
        } else if (daysBetween == 1) {
            return "Yesterday";
        } else if (daysBetween < 7) {
            return daysBetween + " days ago";
        } else {
            return dt.format(DateTimeFormatter.ofPattern("dd MMM"));
        }
    }
}
