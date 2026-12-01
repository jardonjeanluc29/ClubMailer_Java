package fr.jardon.clubmailer.participant;

import jakarta.validation.constraints.Null;

import java.util.Locale;

public enum Sexe {
    H,
    F,
    NON_RENSEIGNE;


    public String libelle() {
        return switch (this) {
            case H  -> "Homme";
            case F  -> "Femme";
            case NON_RENSEIGNE  -> "Non renseigné";
        };
    }

    public static Sexe switchSexeDepuisTexte(String pParticipantSexe) {
        if (pParticipantSexe == null || pParticipantSexe.isBlank()) {
            return Sexe.NON_RENSEIGNE;
        }
        return switch (pParticipantSexe.toLowerCase(Locale.ROOT).trim()) {
            case "h", "homme", "masculin", "m" -> Sexe.H;
            case "f", "femme", "feminin", "féminin" -> Sexe.F;
            default -> Sexe.NON_RENSEIGNE;
        };
    }

}
