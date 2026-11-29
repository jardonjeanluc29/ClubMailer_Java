package fr.jardon.clubmailer.participant;

public enum ResultatEmail {
    INVALIDE,
    VALIDE,
    VIDE;

    public String libelle() {
        return switch (this) {
            case INVALIDE -> "format d'email invalide";
            case VALIDE   -> "format d'email valide";
            case VIDE     -> "email absent";
        };
    }
}