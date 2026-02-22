package pro.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtil {

    public static LocalDate toLocalDate(String value) {

        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        String[] formats = {
            "yyyy-MM-dd",
            "dd-MM-yyyy",
            "dd/MM/yyyy",
            "yyyy/MM/dd"
        };

        for (String format : formats) {
            try {
                return LocalDate.parse(value.trim(),
                        DateTimeFormatter.ofPattern(format));
            } catch (Exception e) {
                // try next format
            }
        }
        return null; // invalid date
    }
}
