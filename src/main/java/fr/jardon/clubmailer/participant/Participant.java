package fr.jardon.clubmailer.participant;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;
import java.util.Locale;
import java.util.Optional;

public record Participant(
        String date,
        @NotBlank(message = "Le nom de l'épreuve du participant est requis.") String epreuve,
        String bonnet,
        @NotBlank(message = "Le nom du participant est requis.") String nom,
        @NotBlank(message = "Le prénom du participant est requis.") String prenom,
        @Email(regexp = "[\\w.+-]+@[\\w-.]+\\.[a-zA-Z]{2,}", message = "Format Email : un point dans le domaine, au moins deux caractères à la fin.")String email,
        @NotNull(message = "Le sexe du participant est requis.") Sexe sexe,
        String dateDeNaissance,
        String mobile,
        @NotBlank(message = "Le numéro de licence du participant est requis.") String licence,
        String club
) {

    public Participant {
        if (email != null) {
            email = email.strip();
        }
    }
    public boolean bigouden() {
        return this.club != null && this.club.toLowerCase(Locale.ROOT).contains("bigouden");
    }

    public String nomComplet() {
        return nom + " " + prenom;
    }

    public Optional<String> emailRenseigne() {
        return Optional.ofNullable(email).filter(e -> !e.isBlank());
    }



}
