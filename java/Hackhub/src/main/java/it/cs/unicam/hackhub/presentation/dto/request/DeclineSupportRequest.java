package it.cs.unicam.hackhub.presentation.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * REST request payload for declining a support call request,
 * optionally proposing an alternative one-hour time slot.
 */
public record DeclineSupportRequest(
        LocalDate proposedDate,
        LocalTime proposedStartTime,
        LocalTime proposedEndTime
) {
}