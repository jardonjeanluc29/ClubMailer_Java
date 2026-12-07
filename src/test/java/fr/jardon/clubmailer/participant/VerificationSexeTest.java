package fr.jardon.clubmailer.participant;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

public class VerificationSexeTest {

    // Version NON Paramétrée pour F
    @Test
    public void sexeDepuisTexte_texteSexeFemme_RenvoieSexeValeurFemme() {
        // Arrange :
        String[] sexeFemme = {"F", "f", " f ", " femme ","Femme", "FEMME", "femme", "feminin", "féminin", "Féminin"};
        // Act :
        // Ici on peut simplifier la lambda lambda -> method(lambda)   par "Sexe::method"
        List<Sexe> listeResultat = Arrays.stream(sexeFemme).map(Sexe::sexeDepuisTexte).toList();
        // Assert :
        assertThat(listeResultat).isNotEmpty().containsOnly(Sexe.F);
    }

    // Version Paramétrée pour H
    @ParameterizedTest
    @ValueSource(strings = {"H", "h", "m", "M", "Homme", "HOMME", "masculin", "MASCULIN", " homme ", " m ", " masculin "})
    public void sexeDepuisTexte_texteSexeHomme_RenvoieSexeValeurHomme(String texteSexe) {
        // Assert :
        assertThat(Sexe.sexeDepuisTexte(texteSexe)).isEqualTo(Sexe.H);
    }

    // Version Paramétrée pour NON_RENSEIGNE
    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"sdfgsdf", "SDD","A", "", "home", "mascu", "     ", "     _", "654", "@masculin", "@F", "'F'", "`H`"})
    public void sexeDepuisTexte_texteSexeNonRenseigne_RenvoieSexeValeurNON_RENSEIGNE(String texteSexe) {
        // Assert :
        assertThat(Sexe.sexeDepuisTexte(texteSexe)).isEqualTo(Sexe.NON_RENSEIGNE);
    }
}
