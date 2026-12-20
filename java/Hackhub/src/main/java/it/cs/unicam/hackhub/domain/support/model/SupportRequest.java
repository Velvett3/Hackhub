package it.cs.unicam.hackhub.domain.support.model;

import jakarta.persistence.*;
import lombok.*;
import it.cs.unicam.hackhub.domain.hackathon.model.Hackathon;
import it.cs.unicam.hackhub.domain.staff.model.Staff;
import it.cs.unicam.hackhub.domain.team.model.Team;
import it.cs.unicam.hackhub.domain.utils.TimeRange;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

@Getter
@Setter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SupportRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private Team team;

    @ManyToOne(optional = false)
    private Hackathon hackathon;

    @ManyToOne(optional = false)
    private Staff mentor;

    @Embedded
    private TimeRange timeRange;

    private LocalDate date;

    private LocalDate proposedDate;

    private LocalTime proposedStartTime;

    private LocalTime proposedEndTime;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private RequestState state = RequestState.PENDING;

    private String callLink;

    public void accept(String linkCall) {
        if (this.state != RequestState.PENDING) {
            throw new IllegalStateException("La richiesta non è in attesa.");
        }
        this.callLink = linkCall;
        this.state = RequestState.SCHEDULED;
    }

    public void declineWithProposal(LocalDate proposedDate, LocalTime proposedStartTime, LocalTime proposedEndTime) {
        if (this.state != RequestState.PENDING) {
            throw new IllegalStateException("La richiesta non è in attesa.");
        }
        this.proposedDate = proposedDate;
        this.proposedStartTime = proposedStartTime;
        this.proposedEndTime = proposedEndTime;
        this.state = RequestState.PROPOSED;
    }

    public void decline() {
        if (this.state != RequestState.PENDING) {
            throw new IllegalStateException("La richiesta non è in attesa.");
        }
        this.state = RequestState.DECLINED;
    }

    public void cancel() {
        if (this.state == RequestState.DECLINED || this.state == RequestState.CANCELLED) {
            throw new IllegalStateException("La richiesta non può più essere annullata.");
        }
        this.state = RequestState.CANCELLED;
    }

    public boolean isMentor(String mentorEmail) {
        return this.mentor != null && Objects.equals(this.mentor.getEmail(), mentorEmail);
    }

    public boolean isLeader(String userEmail) {
        return this.team != null && this.team.isLeader(userEmail);
    }
}