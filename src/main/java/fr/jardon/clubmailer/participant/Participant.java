package fr.jardon.clubmailer.participant;
import java.util.Optional;

public record Participant(String nom, String prenom, String email) {

    public String nomComplet() {
        return nom + " " + prenom;
    }

    public Optional<String> emailRenseigne() {
        return Optional.ofNullable(email).filter(e -> !e.isBlank());
    }
}
