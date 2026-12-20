package it.cs.unicam.hackhub.infrastructure.calendar;

import org.springframework.stereotype.Component;
import it.cs.unicam.hackhub.application.calendar.CalendarHandler;
import it.cs.unicam.hackhub.domain.utils.TimeRange;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Infrastructure adapter implementing {@link CalendarHandler} to simulate
 * scheduling and cancellation of support calls on an external calendar provider.
 */
@Component
public class CalendarAdapter implements CalendarHandler {

    @Override
    public String scheduleCall(String mentorEmail, String teamName, LocalDate date, TimeRange timeRange) {
        String meetingCode = UUID.randomUUID().toString().substring(0, 8);
        return "https://meet.hackhub.unicam.it/" + meetingCode;
    }

    @Override
    public void cancelCall(String mentorEmail, LocalDate date, TimeRange timeRange) {
        // Simulates releasing the booked slot on the external calendar provider
    }
}