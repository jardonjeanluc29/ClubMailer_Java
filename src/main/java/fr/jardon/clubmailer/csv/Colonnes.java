package fr.jardon.clubmailer.csv;

import fr.jardon.clubmailer.participant.Sexe;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public enum Colonnes {
    DATE(true,"Date"),
    EPREUVE(true,"Epreuve", "Épreuve", "Course"),
    BONNET(false,"N° Bonnet", "N°_Bonnet", "N°Bonnet", "Bonnet"),
    NOM(true,"Nom", "Nom de Famille"),
    PRENOM(true,"Prenom", "Prénom"),
    EMAIL(false,"Email", "Courriel", "Adresse Email", "E-Mail", "Adresse E-Mail"),
    SEXE(true,"Sexe", "Genre"),
    DATENAISSANCE(false,"Date de Naissance", "Date Naissance"),
    MOBILE(false,"Mobile", "Téléphone Mobile", "Téléphone Portable", "Telephone Mobile", "Telephone Portable"),
    LICENCE(true,"N° de licence","N°_de_licence", "Numéro De Licence", "Numero De Licence" ),
    CLUB(false,"Club");

    private final boolean headerMvp;
    private final List<String> libelles;

    Colonnes(Boolean pHeaderMvp, String... pLibelles) {
        this.headerMvp = pHeaderMvp;
        this.libelles = List.of(pLibelles);
    }

    public boolean headerMvp() {
        return headerMvp;
    }
    public List<String> libelles() {
        return libelles;
    }
}
