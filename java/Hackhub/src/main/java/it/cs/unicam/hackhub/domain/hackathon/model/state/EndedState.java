package it.cs.unicam.hackhub.domain.hackathon.model.state;

import it.cs.unicam.hackhub.domain.hackathon.model.Hackathon;

public class EndedState extends AbstractHackathonState {

    protected EndedState(Hackathon hackathon) {
        super(hackathon);
    }
}
