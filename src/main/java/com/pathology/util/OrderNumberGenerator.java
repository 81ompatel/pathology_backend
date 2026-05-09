package com.pathology.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderNumberGenerator {

    private static final AtomicInteger sequence = new AtomicInteger(1);
    private static LocalDate currentDate = LocalDate.now();

    public static synchronized String generateOrderNumber() {
        LocalDate today = LocalDate.now();
        if (!today.isEqual(currentDate)) {
            currentDate = today;
            sequence.set(1);
        }
        
        String datePart = today.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String seqPart = String.format("%03d", sequence.getAndIncrement());
        
        return "ORD-" + datePart + "-" + seqPart;
    }
}
