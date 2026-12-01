package fr.jardon.clubmailer.participant;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;

public class SexeTest {

    @Test
    @ValueSource
    public void switchSexeDepuisTexte_texteSexeFemme_RenvoieSexeValeurFemme() {
        // Arrange :
        String[] sexeFemme = {"F", "f","Femme", "FEMME", "femme", "feminin", "féminin", "Féminin"};
        // Act :
        // Ici on peut simplifier la lambda lambda -> method(lambda)   par "Sexe::method"
        List<Sexe> listeResultat = Arrays.stream(sexeFemme).map(Sexe::switchSexeDepuisTexte).toList();
        // Assert :
        assertThat(listeResultat).isNotEmpty().containsOnly(Sexe.F);
    }
    // Version Paramétré pour F
    @ParameterizedTest
    @ValueSource(strings = {"F", "f", " f ", " femme ","Femme", "FEMME", "femme", "feminin", "féminin", "Féminin"})
    public void SwitchSexeDepuisTexte_texteSexeFemme_RenvoieSexeValeurFemme(String texteSexe) {
        // Assert :
        assertThat(Sexe.switchSexeDepuisTexte(texteSexe)).isEqualTo(Sexe.F);
    }

    // Version Paramétré pour H
    @ParameterizedTest
    @ValueSource(strings = {"H", "h", "m", "M", "Homme", "HOMME", "Homme", "masculin", "MASCULIN", " homme ", " m ", " masculin "})
    public void SwitchSexeDepuisTexte_texteSexeHomme_RenvoieSexeValeurHomme(String texteSexe) {
        // Assert :
        assertThat(Sexe.switchSexeDepuisTexte(texteSexe)).isEqualTo(Sexe.H);
    }

    // Version Paramétré pour NON_RENSEIGNE
    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"sdfgsdf", "SDD","A", "", "home", "mascu", "     ", "     _", "@masculin", "@F", "'F'", "`H`"})
    public void SwitchSexeDepuisTexte_texteSexeNonRenseigne_RenvoieSexeValeurNON_RENSEIGNE(String texteSexe) {
        // Assert :
        assertThat(Sexe.switchSexeDepuisTexte(texteSexe)).isEqualTo(Sexe.NON_RENSEIGNE);
    }
}
