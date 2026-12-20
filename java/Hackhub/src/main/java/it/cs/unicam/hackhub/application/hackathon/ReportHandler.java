package it.cs.unicam.hackhub.application.hackathon;

/**
 * Application service interface for managing team reports (segnalazioni)
 * submitted by mentors and evaluated by hackathon organizers.
 */
public interface ReportHandler {

    /**
     * Submits a new violation report against a participating team.
     *
     * @param mentorEmail email of the mentor reporting the team
     * @param hackathonId ID of the hackathon
     * @param teamName    name of the reported team
     * @param description reason for the report
     * @return confirmation message
     */
    String reportTeam(String mentorEmail, Long hackathonId, String teamName, String description);

    /**
     * Evaluates a pending report; if accepted, removes the reported team from the hackathon.
     *
     * @param organizerEmail email of the hackathon organizer
     * @param reportId       ID of the report to evaluate
     * @param accepted       {@code true} to accept the report and disqualify the team, {@code false} to reject it
     * @return confirmation message
     */
    String handleReport(String organizerEmail, Long reportId, boolean accepted);
}