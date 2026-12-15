package unicam.hackhub.presentation.dto.request;

import java.util.List;

/**
 * REST request payload for assigning additional mentors to an existing hackathon.
 */
public record AddMentorsRequest(
        List<String> mentorsEmails
) {
}