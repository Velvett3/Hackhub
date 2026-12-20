package it.cs.unicam.hackhub.application.hackathon;

import it.cs.unicam.hackhub.application.dto.command.CreateHackathonCommand;
import it.cs.unicam.hackhub.application.dto.response.HackathonAssignedResponse;
import it.cs.unicam.hackhub.application.dto.response.HackathonResponse;

import java.util.List;

public interface HackathonHandler {

    /**
     * Validates the input data, creates a new hackathon, and persists it.
     *
     * @param request DTO containing the hackathon configuration, dates, and assigned staff
     * @return a confirmation message with the outcome of the creation
     * @throws IllegalArgumentException if dates, staff references, or constraints are invalid
     */
    String createHackathon(CreateHackathonCommand request);

    /**
     * Declares the winning team for a hackathon and transitions its state to ended.
     *
     * @param organizerEmail email of the organizer performing the operation
     * @param hackathonId    unique identifier of the hackathon
     * @param teamName       name of the winning team registered in the hackathon
     * @return a status message confirming the proclamation
     */
    String declareWinner(String organizerEmail, Long hackathonId, String teamName);

    /**
     * Assigns one or more mentors to an existing hackathon.
     *
     * @param organizerEmail email of the organizer performing the operation
     * @param hackathonId    unique identifier of the hackathon
     * @param mentorsList    list of email addresses of the mentors to assign
     * @return a status message indicating the added mentors
     */
    String addMentors(String organizerEmail, Long hackathonId, List<String> mentorsList);

    /**
     * Retrieves all hackathons publicly visible without authentication.
     *
     * @return list of public {@link HackathonResponse} items
     */
    List<HackathonResponse> getPublicHackathons();

    /**
     * Retrieves all hackathons registered in the system.
     *
     * @return list of all {@link HackathonResponse} items
     */
    List<HackathonResponse> getAllHackathons();

    /**
     * Retrieves detailed information for a specific hackathon.
     *
     * @param hackathonId unique identifier of the hackathon
     * @return {@link HackathonResponse} containing the hackathon details
     */
    HackathonResponse getHackathonDetails(Long hackathonId);

    /**
     * Retrieves hackathons assigned to a specific staff member (organizer, judge, or mentor).
     *
     * @param staffEmail email address of the staff member
     * @return list of {@link HackathonAssignedResponse} items
     */
    List<HackathonAssignedResponse> getAssignedHackathons(String staffEmail);

    /**
     * Retrieves hackathons in which a specific user is participating through a team.
     *
     * @param user email address of the team member
     * @return list of {@link HackathonResponse} items
     */
    List<HackathonResponse> getParticipatingHackathons(String user);
}