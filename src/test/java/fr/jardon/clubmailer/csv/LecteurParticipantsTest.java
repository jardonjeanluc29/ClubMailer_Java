package fr.jardon.clubmailer.csv;

import fr.jardon.clubmailer.participant.Participant;
import fr.jardon.clubmailer.participant.Sexe;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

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
    void lirePath_Format_a_valide_sans_valeur_mobile_renvoieResultatLecture() throws IOException {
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
    void lirePath_Format_a_valide_avec_lignes_vides_renvoieNombnreParticipant() throws IOException {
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
    void lirePath_Format_a_valide_entetes_repetees_renvoieNombnreParticipant() throws IOException {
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
    void lirePath_Format_a_valide_entetes_repetees_avec_fausse_valeur_nom_renvoieNombnreParticipant() throws IOException {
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
}
