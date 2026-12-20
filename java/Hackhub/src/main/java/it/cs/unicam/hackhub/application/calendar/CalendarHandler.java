package it.cs.unicam.hackhub.application.calendar;

import it.cs.unicam.hackhub.domain.utils.TimeRange;

import java.time.LocalDate;

/**
 * Application port defining operations for scheduling and cancelling support calls
 * on an external calendar service.
 */
public interface CalendarHandler {

    /**
     * Schedules a one-hour support call between a mentor and a team.
     *
     * @param mentorEmail email of the mentor hosting the call
     * @param teamName    name of the team requesting support
     * @param date        date of the scheduled call
     * @param timeRange   one-hour time slot of the call
     * @return generated meeting URL
     */
    String scheduleCall(String mentorEmail, String teamName, LocalDate date, TimeRange timeRange);

    /**
     * Cancels a previously scheduled support call and releases the mentor's time slot.
     *
     * @param mentorEmail email of the mentor
     * @param date        date of the scheduled call
     * @param timeRange   one-hour time slot to release
     */
    void cancelCall(String mentorEmail, LocalDate date, TimeRange timeRange);
}