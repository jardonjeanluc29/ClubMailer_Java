package fr.jardon.clubmailer.envoi;

import fr.jardon.clubmailer.participant.Participant;
import fr.jardon.clubmailer.participant.ResultatEmail;

public final class ModeleConfirmation {

    private ModeleConfirmation() {}

    public static String corps(Participant pParticipant) {
        return """
               Bonjour %s,

               Votre inscription est bien enregistrée.
               Le club
               Votre email : %s
               Cordialement.
               """.formatted(
                pParticipant.nomComplet(),
                pParticipant.emailRenseigne().orElse(ResultatEmail.VIDE.libelle()));
    }
}