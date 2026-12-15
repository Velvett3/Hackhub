package unicam.hackhub.presentation.dto.request;

/**
 * REST request payload for inviting a user to join a team.
 */
public record InviteUserRequest(
        String userEmail,
        String teamName
) {
}