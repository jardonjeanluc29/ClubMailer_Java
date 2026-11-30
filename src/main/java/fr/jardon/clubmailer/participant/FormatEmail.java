package fr.jardon.clubmailer.participant;

public enum FormatEmail {
    FORMAT_INVALIDE,
    FORMAT_VALIDE,
    VIDE;

    public String libelle() {
        return switch (this) {
            case FORMAT_INVALIDE -> "format d'email invalide";
            case FORMAT_VALIDE   -> "format d'email valide";
            case VIDE     -> "non renseigné";
        };
    }
}