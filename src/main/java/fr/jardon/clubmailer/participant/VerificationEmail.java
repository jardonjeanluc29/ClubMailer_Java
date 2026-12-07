package fr.jardon.clubmailer.participant;
import jakarta.validation.Validator;


public class VerificationEmail {

    private final Validator validateur;

    public VerificationEmail(Validator pValidator) {
        this.validateur = pValidator;
    }

    public FormatEmail validationEmail(Participant pParticipant) {
        // /!\ On teste la BOÎTE (emailRenseigne()), pas le texte (email()) /!\
        // emailRenseigne() renvoie un Optional<String> : une boîte vide ou pleine,
        // fabriquée par Optional.ofNullable(email).filter(e -> !e.isBlank()).
        // La boîte est vide pour null, "" et "   " ; elle n'est jamais null elle-même.
        // Si on testait le texte avec email().isEmpty() :
        //   - null  -> NullPointerException (aucun objet en mémoire) ;
        //   - "   " -> false : un email fait d'espaces passerait pour renseigné.
        // Alternative : if (participant.email() == null || participant.email().isBlank()) { ... }
        if (pParticipant.emailRenseigne().isEmpty()) {
            return FormatEmail.VIDE;
        }
        if (validationEmailConstraint(pParticipant)) {
            return FormatEmail.FORMAT_VALIDE;
        }
        return FormatEmail.FORMAT_INVALIDE;
    }

    private boolean validationEmailConstraint(Participant pParticipant) {
        return validateur.validateProperty(pParticipant, "email").isEmpty(); // set d'erreurs retourné == 0 || .isEmpty()
    }
}
