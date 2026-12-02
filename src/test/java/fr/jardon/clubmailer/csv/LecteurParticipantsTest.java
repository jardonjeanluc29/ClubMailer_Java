package fr.jardon.clubmailer.csv;

import fr.jardon.clubmailer.participant.Participant;
import fr.jardon.clubmailer.participant.Sexe;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertAll;

public class LecteurParticipantsTest {

    @Test
    public void lirePath_fichierCSV_renvoieResultatLecture() throws IOException {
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
                        "",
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
                () -> assertThat(resultatLecture.listeParticipants()).extracting(p -> p).asList().containsAll(listeParticipantsAttendue)
        );
    }


    @Test
    void  lirePath_FormatASanSLicence_RenvoieIllegalArgumentException() {
        // Arrange :
        Path pathCsvSansLicence = LectureFichierTest.FORMAT_A_SANS_LICENCE;
        String headerAttendu = LecteurParticipants.LICENCE_COLONNE;
        // Act & Assert :
        LecteurParticipants lecteurParticipant = new LecteurParticipants();
        assertThatThrownBy(() -> lecteurParticipant.lirePath(pathCsvSansLicence))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("headers est manquant")
                .hasMessageContaining(headerAttendu);

    }
}
