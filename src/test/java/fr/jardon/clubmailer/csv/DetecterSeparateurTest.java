package fr.jardon.clubmailer.csv;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;

import static fr.jardon.clubmailer.csv.LectureFichierTest.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DetecterSeparateurTest {

    @Test
    void detecterSeparateur_format_a_valide_RenvoieDelimiteurPointVirgule() throws IOException {
        // Arrange :
        Path path = FORMAT_A_VALIDE;
        String delimiteurAttendu = ";";
        // Act :
        String  resultat = LecteurParticipants.detecterSeparateur(path, StandardCharsets.UTF_8);
        // Assert :
        assertThat(resultat).isEqualTo(delimiteurAttendu);
    }

    @Test
    void detecterSeparateur_format_a_valide_avec_tabulation_RenvoieDelimiteurTabulation() throws IOException {
        // Arrange :
        Path path = FORMAT_A_VALIDE_AVEC_TABULATION;
        String delimiteurAttendu = "\t";
        // Act :
        String  resultat = LecteurParticipants.detecterSeparateur(path, StandardCharsets.UTF_8);
        // Assert :
        assertThat(resultat).isEqualTo(delimiteurAttendu);
    }

    @Test
    void detecterSeparateur_format_a_valide_avec_faux_delimiteur_tiret_renvoieLevelOfIllegalArgumentException() throws IOException {
        // Arrange :
        Path path = FORMAT_A_VALIDE_AVEC_FAUX_DELIMITER_TIRET;
        // Act & Assert:
        assertThatThrownBy(() -> LecteurParticipants.detecterSeparateur(path, StandardCharsets.UTF_8))
                .isExactlyInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[Fichier]");
    }

}
