package it.cs.unicam.hackhub.domain.team.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import it.cs.unicam.hackhub.domain.user.model.User;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "teams")
public class Team {

    @Id
    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String leaderEmail;

    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL)
    private Set<User> members;

    private double balance;

    public Team(String teamName, User user) {
        this.name = teamName;
        this.leaderEmail = user.getEmail();
        this.members = new HashSet<>();
        this.members.add(user);
        this.balance = 0;
    }

    public void addMember(User user) {
        this.members.add(user);
    }

    public boolean isLeader(String userEmail) {
        return Objects.equals(this.leaderEmail, userEmail);
    }

    public boolean hasMember(String userEmail) {
        return this.members != null &&
                this.members.stream().anyMatch(u -> Objects.equals(u.getEmail(), userEmail));
    }

    public void increaseBalance(double amount) {
        this.balance += amount;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Team team &&
                Objects.equals(name, team.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}