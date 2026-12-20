package it.cs.unicam.hackhub.application.invitation;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import it.cs.unicam.hackhub.application.dto.response.InvitoResponse;
import it.cs.unicam.hackhub.domain.hackathon.repository.HackathonRepository;
import it.cs.unicam.hackhub.domain.invitation.domain.Invitation;
import it.cs.unicam.hackhub.domain.invitation.domain.InvitationId;
import it.cs.unicam.hackhub.domain.invitation.repository.InvitationRepository;
import it.cs.unicam.hackhub.domain.team.model.Team;
import it.cs.unicam.hackhub.domain.team.repository.TeamRepository;
import it.cs.unicam.hackhub.domain.user.model.User;
import it.cs.unicam.hackhub.domain.user.repository.UserRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@Primary
public class InvitationHandlerImp implements InvitationHandler {

    private final UserRepository userRepository;
    private final InvitationRepository invitationRepository;
    private final TeamRepository teamRepository;
    private final HackathonRepository hackathonRepository;

    public InvitationHandlerImp(UserRepository userRepository,
                                 InvitationRepository invitationRepository,
                                 TeamRepository teamRepository,
                                 HackathonRepository hackathonRepository) {
        this.userRepository = userRepository;
        this.invitationRepository = invitationRepository;
        this.teamRepository = teamRepository;
        this.hackathonRepository = hackathonRepository;
    }

    @Override
    public String inviteUser(String userId, String teamMember) {
        if (!validateEmail(userId)) {
            throw new IllegalArgumentException("Invalid email address");
        }

        User user = getUser(userId);
        User teamUser = getUser(teamMember);
        Team team = teamUser.getTeam();

        if (invitationRepository.existsById(new InvitationId(team, user))) {
            throw new IllegalArgumentException("Invitation already exists");
        }

        Invitation invitation = new Invitation(LocalDate.now(), team, user);
        invitationRepository.save(invitation);

        return "Invitation saved";
    }

    @Override
    public String acceptInvitation(String userEmail, String teamName) {
        User user = getUser(userEmail);
        Team team = getTeam(teamName);
        InvitationId invitationId = new InvitationId(team, user);

        Invitation invitation = findInvitation(invitationId);

        if (hackathonRepository.inActiveHackathon(invitation.getId().getTeam())) {
            throw new IllegalArgumentException("Can't accept, team in a active hackathon");
        }

        invitation.accept();
        invitationRepository.delete(invitation);

        return "Invitation accepted";
    }

    @Override
    public String declineInvitation(String userEmail, String teamName) {
        User user = getUser(userEmail);
        Team team = getTeam(teamName);
        InvitationId invitationId = new InvitationId(team, user);

        Invitation invitation = findInvitation(invitationId);
        invitationRepository.delete(invitation);

        return "Invitation deleted";
    }

    @Override
    public List<InvitoResponse> getInvitations(String userId) {
        return invitationRepository.findAll(userId).stream()
                .map(i -> new InvitoResponse(
                        i.getDate(),
                        i.getId().getTeam().getName(),
                        i.getId().getReceiver().getEmail())
                ).collect(Collectors.toList());
    }

    @Override
    public void createInvitations(Team team, List<String> invitedUsers) {
        if (invitedUsers == null || invitedUsers.isEmpty()) return;

        List<User> users = userRepository.findAllById(invitedUsers);

        List<Invitation> invitations = users.stream()
                .map(user -> new Invitation(LocalDate.now(), team, user))
                .collect(Collectors.toList());

        invitationRepository.saveAll(invitations);
    }

    private boolean validateEmail(String email) {
        Pattern pattern = Pattern.compile("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" + "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$");
        if (email == null || email.isEmpty()) return false;

        Matcher matcher = pattern.matcher(email);
        return matcher.matches();
    }

    private Invitation findInvitation(InvitationId invitationId) {
        Invitation invitation = invitationRepository.findById(invitationId).orElse(null);

        if (invitation == null) {
            throw new IllegalArgumentException("Invitation not found");
        }

        return invitation;
    }

    private User getUser(String email) {
        User user = userRepository.findById(email).orElse(null);

        if (user == null) {
            throw new IllegalArgumentException("User not found");
        }

        return user;
    }

    private Team getTeam(String teamName) {
        Team team = teamRepository.findById(teamName).orElse(null);
        if (team == null) {
            throw new IllegalArgumentException("Team not found");
        }

        return team;
    }
}