package ehcm.webapps.fluffy.utils;

import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/**
 * A Format class that uses DateTimeFormatter so that it can be
 * used with WOTextField and WOString's formatter. It will parse 
 * date strings into java.time.LocalDate objects and back to
 * string.
 */
public class LocalDateFormat extends Format {

    private static final long serialVersionUID = 1L;

    // Cache so repeated calls with the same pattern reuse one instance
    // instead of allocating a new formatter (and parsing the pattern
    // string) every time. computeIfAbsent is atomic per key, so concurrent
    // callers can't race to create duplicates for the same pattern.
    private static final ConcurrentMap<String, LocalDateFormat> CACHE = new ConcurrentHashMap<>();

    private final DateTimeFormatter dateFormatter;

    public static LocalDateFormat ofPattern(String pattern) {
        return CACHE.computeIfAbsent(pattern, LocalDateFormat::new);
    }

    protected LocalDateFormat(String pattern) {
        this.dateFormatter = DateTimeFormatter.ofPattern(pattern);
    }

    @Override
    public StringBuffer format(Object obj, StringBuffer toAppendTo, FieldPosition pos) {
        TemporalAccessor temporal = (TemporalAccessor) obj;
        toAppendTo.append(dateFormatter.format(temporal));
        return toAppendTo;
    }

    @Override
    public Object parseObject(String source, ParsePosition pos) {
        try {
            TemporalAccessor parsed = dateFormatter.parse(source, pos);
            if (parsed == null) {
                return null;
            }
            return LocalDate.from(parsed);
        }
        catch (DateTimeException ex) {
            if (pos.getErrorIndex() < 0) {
                pos.setErrorIndex(pos.getIndex());
            }
            return null;
        }
    }

    /**
     * Returns the singleton LocalDateFormats instance.
     */
    public static LocalDateFormats formats() {
        return LocalDateFormatsHolder.INSTANCE;
    }

    /**
     * Lazy-loaded singleton holder.
     */
    private static class LocalDateFormatsHolder {
        private static final LocalDateFormats INSTANCE =
                new LocalDateFormats();
    }
}
