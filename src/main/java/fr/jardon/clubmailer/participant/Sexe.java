package fr.jardon.clubmailer.participant;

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


    public static Sexe depuisTexte(String pParticipantSexe) {
        if (pParticipantSexe == null || pParticipantSexe.isBlank()) {
            return Sexe.NON_RENSEIGNE;
        }
        return Sexe.valueOf(pParticipantSexe.trim().toUpperCase(Locale.ROOT));
    }
}
