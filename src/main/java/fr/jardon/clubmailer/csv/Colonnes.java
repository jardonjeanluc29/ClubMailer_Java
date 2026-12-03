package fr.jardon.clubmailer.csv;

import fr.jardon.clubmailer.participant.Sexe;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public enum Colonnes {
    DATE(false,"Date"),
    EPREUVE(true,"Epreuve", "Épreuve", "Course"),
    BONNET(false,"N° Bonnet", "N°_Bonnet", "N°Bonnet", "Bonnet"),
    NOM(true,"Nom", "Nom de Famille"),
    PRENOM(true,"Prenom", "Prénom"),
    EMAIL(false,"Email", "Courriel", "Adresse Email", "E-Mail", "Adresse E-Mail"),
    SEXE(true,"Sexe", "Genre"),
    DATE_NAISSANCE(false,"Date de Naissance", "Date Naissance"),
    MOBILE(false,"Mobile", "Téléphone Mobile", "Téléphone Portable", "Telephone Mobile", "Telephone Portable"),
    LICENCE(true,"N° de licence","N°_de_licence", "Numéro De Licence", "Numero De Licence" ),
    CLUB(false,"Club");

    private final Boolean boolHeaderMvp;
    private final List<String> libelles;
    static final List<Boolean> COLONNE_MVP = List.of(EPREUVE.boolHeaderMvp(), NOM.boolHeaderMvp(), PRENOM.boolHeaderMvp(), EMAIL.boolHeaderMvp(), LICENCE.boolHeaderMvp());

    Colonnes(Boolean pHeaderMvp, String... pLibelles) {
        this.boolHeaderMvp = pHeaderMvp;
        this.libelles = List.of(pLibelles);
    }

    public Boolean boolHeaderMvp() {
        return boolHeaderMvp;
    }
    public List<String> libelles() {
        return libelles;
    }


    Optional<String> verifierLibellesPresent(Map<String, Integer> pHeaders) {
        for (String libelle : libelles()) {
            if (pHeaders.containsKey(libelle)) {
                return Optional.ofNullable(libelle);
            }
        }
        return Optional.empty();
    }

}
