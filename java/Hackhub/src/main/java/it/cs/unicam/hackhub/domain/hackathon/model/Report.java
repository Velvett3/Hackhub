package it.cs.unicam.hackhub.domain.hackathon.model;

import jakarta.persistence.*;
import lombok.*;
import it.cs.unicam.hackhub.domain.staff.model.Staff;
import it.cs.unicam.hackhub.domain.team.model.Team;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Builder
@AllArgsConstructor
public class Report {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Team team;

    @ManyToOne
    private Hackathon hackathon;

    @ManyToOne
    private Staff mentor;

    @ManyToOne
    private Staff organizer;

    @Column(nullable = false, length = 1000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private ReportStatus status = ReportStatus.PENDING;

    public void accept(Staff organizer) {
        if (this.status != ReportStatus.PENDING) {
            throw new IllegalStateException("La segnalazione è già stata gestita.");
        }
        this.organizer = organizer;
        this.status = ReportStatus.ACCEPTED;
    }

    public void reject(Staff organizer) {
        if (this.status != ReportStatus.PENDING) {
            throw new IllegalStateException("La segnalazione è già stata gestita.");
        }
        this.organizer = organizer;
        this.status = ReportStatus.REJECTED;
    }
}