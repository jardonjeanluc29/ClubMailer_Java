package fr.jardon.clubmailer.csv;

import fr.jardon.clubmailer.participant.Participant;
import fr.jardon.clubmailer.participant.Sexe;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static fr.jardon.clubmailer.csv.LectureFichierTest.*;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

public class LecteurParticipantsTest {

    @Test
    void lirePath_fichierCSV_renvoieResultatLecture() throws IOException {
        // Arrange :
        Path path = LectureFichierTest.FORMAT_A_VALIDE;
        List<Participant> listeParticipantsAttendue = new ArrayList<Participant>(List.of(
                new Participant(
                        "01/01/2025 10:00",
                        "Course Mock 5 Km",
                        "101",
                        "MOCKNOM1",
                        "Alice",
                        "alice.mock1@example.com",
                        Sexe.F,
                        "01/01/2000",
                        "0600000001",
                        "0000001",
                        "CLUB MOCK"
                ),
                new Participant(
                        "01/01/2025 10:05",
                        "Course Mock 5 Km",
                        "102",
                        "MOCKNOM2",
                        "Bruno",
                        "bruno.mock2@example.com",
                        Sexe.H,
                        "02/02/2001",
                        null,
                        "0000002",
                        "CLUB MOCK"
                ),
                new Participant(
                        "01/01/2025 10:10",
                        "Course Mock 10 Km",
                        "103",
                        "MOCKNOM3",
                        "Chloé",
                        "chloe.mock3@example.com",
                        Sexe.F,
                        "03/03/2002",
                        "0600000003",
                        "0000003",
                        "CLUB MOCK"
                ))
        );
        int nombreLignesAttendue = 3;
        // Act :
        LecteurParticipants lecteurParticipants = new LecteurParticipants();
        ResultatLecture resultatLecture = lecteurParticipants.lirePath(path);
        // Assert :
        assertAll(
                () -> assertThat(resultatLecture.listeParticipants()).isEqualTo(listeParticipantsAttendue),
                () -> assertThat(resultatLecture.lignesTotalesFichierBrut()).isEqualTo(nombreLignesAttendue),
                // Le "asList()" permet d'acceder aux assert de List
                () -> assertThat(resultatLecture.listeParticipants()).extracting(p -> p).asList().containsAll(listeParticipantsAttendue),
                () -> assertThat(resultatLecture.listeParticipants().stream().map(Participant::mobile)).containsNull()
        );
    }


    @Test
    void lirePath_Format_a_sans_date_de_naissance_valeur_mobile_renvoieResultatLectureAvecCaseNull() throws IOException {
        // Arrange :
        Path path = FORMAT_A_SANS_DATE_NAISSANCE;
        int nombreLignesAttendue = 3;
        // Act :
        ResultatLecture resultat = new LecteurParticipants().lirePath(path);
        // Assert :
        assertAll(
                () -> assertThat(resultat.listeParticipants()).extracting(Participant::dateDeNaissance).containsOnlyNulls(),
                () -> assertThat(resultat.lignesTotalesFichierBrut()).isEqualTo(nombreLignesAttendue)
        );
    }

    @Test
    void lirePath_Format_a_valide_sans_valeur_mobile_RenvoieResultatLecture() throws IOException {
        // Arrange :
        Path path = FORMAT_A_SANS_VALEUR_MOBILE;
        int nombreLignesAttendue = 3;
        // Act :
        ResultatLecture resultat = new LecteurParticipants().lirePath(path);
        // Assert :
        assertAll(
                () -> assertThat(resultat.listeParticipants()).extracting(Participant::mobile).containsNull(),
                () -> assertThat(resultat.lignesTotalesFichierBrut()).isEqualTo(nombreLignesAttendue)
        );
    }

    @Test
    void lirePath_Format_a_sans_licence_renvoieIllegalArgumentException() {
        // Arrange :
        Path path = FORMAT_A_SANS_LICENCE;
        // Act & Assert :
        assertThatThrownBy(() -> new LecteurParticipants().lirePath(path)).isExactlyInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("headers est manquant")
                .hasMessageContaining(Colonnes.LICENCE.name());
    }

    @Test
    void lirePath_Format_a_valide_avec_lignes_vides_renvoieNombreParticipants() throws IOException {
        // Arrange :
        Path path = FORMAT_A_VALIDE_AVEC_LIGNES_VIDES;
        int nombreLignesAttendue = 8;
        List<String> listeParticipantsAttendue = List.of("MOCKNOM1",
                "MOCKNOM2", "MOCKNOM3");
        // Act :
        ResultatLecture resultat = new LecteurParticipants().lirePath(path);
        // Assert :
        assertAll(
                () -> assertThat(resultat.lignesTotalesFichierBrut()).isEqualTo(nombreLignesAttendue),
                () -> assertThat(resultat.listeParticipants())
                        .extracting(Participant::nom).asList()
                        .containsExactlyElementsOf(listeParticipantsAttendue)
        );
    }

    @Test
    void lirePath_Format_a_valide_entetes_repetees_renvoieNombreParticipants() throws IOException {
        // Arrange :
        Path path = FORMAT_A_VALIDE_AVEC_ENTETES_REPETEES;
        List<String> listeParticipantsNomAttendus = List.of("MOCKNOM1",
                "MOCKNOM2", "MOCKNOM3");
        int nombreLignesAttendues = 6;
        // Act :
        ResultatLecture resultat = new LecteurParticipants().lirePath(path);
        // Assert :
        assertAll(
                () -> assertThat(resultat.lignesTotalesFichierBrut()).isEqualTo(nombreLignesAttendues),
                () -> assertThat(resultat.listeParticipants())
                        .extracting(Participant::nom).asList()
                        .containsExactlyElementsOf(listeParticipantsNomAttendus)
        );
    }

    @Test
    void lirePath_Format_a_valide_entetes_repetees_avec_fausses_valeurs_nom_renvoieNombreParticipants() throws IOException {
        // Arrange :
        Path path = FORMAT_A_VALIDE_AVEC_ENTETES_REPETEES_FAUSSE_VALEUR_NOM;
        List<String> listeParticipantsNomAttendus = List.of("MOCKNOM1",
                "nom", "Nom");
        int nombreLignesAttendues = 6;
        // Act :
        ResultatLecture resultat = new LecteurParticipants().lirePath(path);
        // Assert :
        assertAll(
                () -> assertThat(resultat.lignesTotalesFichierBrut()).isEqualTo(nombreLignesAttendues),
                () -> assertThat(resultat.listeParticipants())
                        .extracting(Participant::nom).asList()
                        .containsExactlyElementsOf(listeParticipantsNomAttendus)
        );
    }

    @ParameterizedTest
    @MethodSource("fournirPathValidesDelimiter")
    void lirePath_format_a_valide_delimiteur_valide_RenvoieResultatLecture(Path pPath, String pDelimiter) throws IOException {
        // Arrange
        List<String> listeParticipantsNomAttendus = List.of("MOCKNOM1", "MOCKNOM2", "MOCKNOM3");
        // Act : on récupère le ResultatLecture retourné par lirePath
        ResultatLecture resultat = new LecteurParticipants().lirePath(pPath);
        // Assert
        assertAll(
                () -> assertThat(resultat.delimiter()).isEqualTo(pDelimiter),
                () -> assertThat(resultat.listeParticipants())
                        .extracting(Participant::nom)
                        .containsExactlyElementsOf(listeParticipantsNomAttendus),
                () -> assertThat(resultat.lignesTotalesFichierBrut()).isEqualTo(3)
        );
    }

    private static Stream<Arguments> fournirPathValidesDelimiter() {
        return Stream.of(
                Arguments.of(FORMAT_A_VALIDE, ";"),
                Arguments.of(FORMAT_A_VALIDE_AVEC_TABULATION, "\t")
        );
    }

    @Test
    void lirePath_format_a_valide_delimiteur_invalide_RenvoieResultatLecture() throws IOException {
        // Arrange :
        Path path = FORMAT_A_VALIDE_AVEC_FAUX_DELIMITER_TIRET;
        // Act & Assert :
        assertThatThrownBy(() -> new LecteurParticipants().lirePath(path))
                .isExactlyInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[Fichier]");
    }

    @Test
    void lirePath_format_vide_RenvoieLevelOfIllegalArgumentException() throws IOException {
        // Arrange :
        Path path = FORMAT_VIDE;
        // Act & Assert :
        assertThatThrownBy(() -> new LecteurParticipants().lirePath(path))
                .isExactlyInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[Fichier]");
    }

    @Test
    void lirePath_format_inconnu_RenvoieLevelOfIllegalArgumentException() throws IOException {
        // Arrange
        Path path = FORMAT_ENCODAGE_INCONNU;
        // Act : on récupère le ResultatLecture retourné par lirePath
        // Act & Assert :
        assertThatThrownBy(() -> new LecteurParticipants().lirePath(path))
                .isExactlyInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[Fichier]");
    }

    @ParameterizedTest
    @MethodSource("fournirPathValidesBOMaETb")
    void lirePath_Format_a_b_bom_valides_RenvoieResultatLectureValide(Path pPath, Charset pEncodage, String pDelimiter, int pNbreLignesBrut) throws IOException {
        // Arrange
        List<String> listeParticipantsNomAttendus = List.of("MOCKNOM1", "MOCKNOM2", "MOCKNOM3");
        // Act : on récupère le ResultatLecture retourné par lirePath
        ResultatLecture resultat = new LecteurParticipants().lirePath(pPath);
        // Assert :
        assertAll(
                () -> assertThat(resultat.encodage()).isEqualTo(pEncodage),
                () -> assertThat(resultat.listeParticipants())
                        .extracting(Participant::nom)
                        .containsExactlyElementsOf(listeParticipantsNomAttendus),
                () -> assertThat(resultat.lignesTotalesFichierBrut()).isEqualTo(pNbreLignesBrut),
                () -> assertThat(resultat.delimiter()).isEqualTo(pDelimiter)
        );
    }
    private static Stream<Arguments> fournirPathValidesBOMaETb() {
        return Stream.of(
                Arguments.of(FORMAT_A_VALIDE, StandardCharsets.UTF_8, ";", 3),
                Arguments.of(FORMAT_A_VALIDE_AVEC_TABULATION, StandardCharsets.UTF_8, "\t", 3),
                Arguments.of(FORMAT_B_VALIDE, Charset.forName("Windows-1252"), "\t", 3),
                Arguments.of(FORMAT_B_ENTETES_REPETEES, Charset.forName("Windows-1252"), "\t", 9)
        );
    }

    @Test
    void lirePath_Format_inconnu_virgule_RenvoieLevelOfIllegalArgumentException() {
        // Arrange
        Path path = FORMAT_INCONNU_VIRGULE;
        // Act & Assert :
        assertThatThrownBy(() -> new LecteurParticipants().lirePath(path))
                .isExactlyInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("[Fichier]");
    }

    @Test
    void lirePath_Format_a_valide_entetes_repetees_avec_renvoieResultatLectureValide() throws IOException {
        // Arrange :
        Path path = FORMAT_A_VALIDE_AVEC_ENTETES_REPETEES;
        List<String> listeParticipantsNomAttendus = List.of("MOCKNOM1",
                "MOCKNOM2", "MOCKNOM3");
        int nombreLignesAttendues = 6;
        // Act :
        ResultatLecture resultat = new LecteurParticipants().lirePath(path);
        // Assert :
        assertAll(
                () -> assertThat(resultat.lignesTotalesFichierBrut()).isEqualTo(nombreLignesAttendues),
                () -> assertThat(resultat.listeParticipants())
                        .extracting(Participant::nom).asList()
                        .containsExactlyElementsOf(listeParticipantsNomAttendus)
        );
    }
}
