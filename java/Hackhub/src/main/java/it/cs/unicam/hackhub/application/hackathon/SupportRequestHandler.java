package it.cs.unicam.hackhub.application.hackathon;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Application service interface for managing support call requests
 * between team leaders and hackathon mentors.
 */
public interface SupportRequestHandler {

    /**
     * Submits a new one-hour support call request from a team leader to a mentor.
     *
     * @param userEmail   email of the requesting team leader
     * @param hackathonId ID of the hackathon
     * @param mentorEmail email of the selected mentor
     * @param date        requested date within the hackathon period
     * @param startTime   start time (full hour)
     * @param endTime     end time (exactly one hour after startTime)
     * @return confirmation message
     */
    String requestSupport(String userEmail, Long hackathonId, String mentorEmail,
                          LocalDate date, LocalTime startTime, LocalTime endTime);

    /**
     * Accepts a pending support request, schedules the event on the external calendar,
     * and stores the generated meeting link.
     *
     * @param mentorEmail email of the mentor accepting the request
     * @param requestId   ID of the support request
     * @return the generated call link
     */
    String acceptSupportRequest(String mentorEmail, Long requestId);

    /**
     * Declines a pending support request, optionally proposing an alternative one-hour slot.
     *
     * @param mentorEmail       email of the mentor declining the request
     * @param requestId         ID of the support request
     * @param proposedDate      optional alternative date (null for plain rejection)
     * @param proposedStartTime optional alternative start time
     * @param proposedEndTime   optional alternative end time
     * @return confirmation message
     */
    String declineSupportRequest(String mentorEmail, Long requestId,
                                 LocalDate proposedDate, LocalTime proposedStartTime, LocalTime proposedEndTime);

    /**
     * Cancels an active support request by the team leader and releases the calendar slot if already scheduled.
     *
     * @param userEmail email of the team leader
     * @param requestId ID of the support request
     * @return confirmation message
     */
    String cancelSupportRequest(String userEmail, Long requestId);
}