package fr.jardon.clubmailer.envoi;

public sealed interface ResultatEnvoi {

    record Envoye(String destinataire) implements ResultatEnvoi {}
    record Ignore(String destinataire, String motif) implements ResultatEnvoi {}
    record Echec(String destinataire, String erreur) implements ResultatEnvoi {}

    static String resume(ResultatEnvoi pResultatEnvoi) {
        return switch (pResultatEnvoi) {
            case Envoye(String pDestinataire)                     -> "Email Envoyé : " + pDestinataire;
            case Ignore(String pDestinataire, String pMotif)      -> "Email Ignoré : " + pMotif + " Pour : " + pDestinataire;
            case Echec(String pDestinataire, String pErreur)    -> "Erreur : " + pErreur + " Pour : " + pDestinataire;
        };
    }
}
