package fr.jardon.clubmailer.csv;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LectureFichierTest {

    static final Path FORMAT_A_VALIDE = Path.of("src", "test", "resources", "fixtures", "format_a_valide.csv");
    static final Path FORMAT_A_SANS_DATE_NAISSANCE = Path.of("src", "test", "resources", "fixtures", "format_a_sans_date_naissance.csv");
    static final Path FORMAT_A_SANS_LICENCE = Path.of("src", "test", "resources", "fixtures", "format_a_sans_licence.csv");
    static final Path FORMAT_B_ENTETES_REPETEES = Path.of("src", "test", "resources", "fixtures", "format_b_entetes_repetes.csv");
    static final Path FORMAT_B_VALIDE = Path.of("src", "test", "resources", "fixtures", "format_b_valide.csv");
    static final Path FORMAT_INCONNU_VIRGULE = Path.of("src", "test", "resources", "fixtures", "format_inconnu_virgule.csv");
    static final Path FICHIER_INEXISTANT = Path.of("src", "test", "resources", "fixtures", "aucun.csv");
    static final Path FORMAT_A_SANS_VALEUR_MOBILE = Path.of("src", "test", "resources", "fixtures", "format_a_valide_sans_valeur_mobile.csv");
    static final Path FORMAT_A_VALIDE_AVEC_LIGNES_VIDES = Path.of("src", "test", "resources", "fixtures", "format_a_valide_avec_lignes_vides__blanc_et_separateur_only.csv");
    static final Path FORMAT_A_VALIDE_AVEC_ENTETES_REPETEES = Path.of("src", "test", "resources", "fixtures", "format_a_valide_avec_entetes_repetees.csv");
    static final Path FORMAT_A_VALIDE_AVEC_ENTETES_REPETEES_FAUSSE_VALEUR_NOM = Path.of("src", "test", "resources", "fixtures", "format_a_valide_avec_entetes_repetees_avec_fausses_valeurs_nom.csv");
    static final Path FORMAT_A_VALIDE_AVEC_TABULATION = Path.of("src", "test", "resources", "fixtures", "format_a_valide_avec_tabulation.csv");
    static final Path FORMAT_A_VALIDE_AVEC_FAUX_DELIMITER_TIRET = Path.of("src", "test", "resources", "fixtures", "format_a_valide_faux_delimiteur_tiret.csv");
    static final Path FORMAT_VIDE = Path.of("src", "test", "resources", "fixtures", "format_vide.csv");
    static final Path FORMAT_ENCODAGE_INCONNU = Path.of("src", "test", "resources", "fixtures", "format_inconnu_encodage.csv");
    static final Path FORMAT_A_4SEPARATEUR_5ENTETES = Path.of("src", "test", "resources", "fixtures", "format_a_4separateurs_5entetes.csv");
    static final Path FORMAT_A_3SEPARATEUR_4ENTETES = Path.of("src", "test", "resources", "fixtures", "format_a_3separateurs_4entetes.csv");


    @Test
    void readAllLines_formatAValide_renvoieQuatreLignesAvecBom() throws IOException {
        // Arrange :
        int nombreLigneFichier = 4;
        // Act :
        List<String> listeLignes = Files.readAllLines(FORMAT_A_VALIDE, StandardCharsets.UTF_8);
        // Assert :
        assertThat(listeLignes).hasSize(nombreLigneFichier);
        assertThat(listeLignes.getFirst()).startsWith("\uFEFFDate;");
    }

    @Test
    // NoSuchFileException est une sous-classe de IOException : elle signifie « fichier introuvable »
    // Ici on test juste cette sous-classe attrapée par le catch IOException ioEx
    void readAllLines_fichierInexistant_renvoieNoSuchFileException() {
        // Act & Assert :
        assertThatThrownBy(() -> Files.readAllLines(FICHIER_INEXISTANT, StandardCharsets.UTF_8))
                .isInstanceOf(NoSuchFileException.class);
    }

    @Test
    // ioEx (NoSuchFileException, attrapée par catch IOException) devient la cause de la nouvelle IOException ;
    // le message testé est celui de la nouvelle IOException, hasCauseInstanceOf vérifie le type de ioEx
    void lireFichierCsv_fichierInexistant_leveIOExceptionAvecCause() throws IOException {
        // Arrange :
        Path cheminCsvInexistant = FICHIER_INEXISTANT;
        LecteurParticipants lecteur = new LecteurParticipants();
        // Assert :
        assertThatThrownBy(() ->
                lecteur.lireFichierCsv(cheminCsvInexistant))
                .isInstanceOf(IOException.class)
                .hasMessageContaining("Lecture impossible")
                .hasCauseInstanceOf(NoSuchFileException.class);
    }

}
