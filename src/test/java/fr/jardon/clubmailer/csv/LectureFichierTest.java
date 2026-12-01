package fr.jardon.clubmailer.csv;

import org.junit.jupiter.api.Test;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import static java.nio.charset.StandardCharsets.UTF_8;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class LectureFichierTest {

    private static final Path FORMAT_A_VALIDE = Path.of("src", "test", "resources", "fixtures", "format_a_valide.csv");
    private static final Path FORMAT_A_SANS_LICENCE = Path.of("src", "test", "resources", "fixtures", "format_a_sans_licence");
    private static final Path FORMAT_B_ENTETES_REPETEES = Path.of("src", "test", "resources", "fixtures", "format_b_entetes_repetes.csv");
    private static final Path FORMAT_B_VALIDE = Path.of("src", "test", "resources", "fixtures", "format_b_valide.csv");
    private static final Path FORMAT_INCONNU_VIRGULE = Path.of("src", "test", "resources", "fixtures", "format_inconnu_virgule.csv");
    private static final Path FICHIER_INEXISTANT = Path.of("src", "test", "resources", "fixtures", "aucun.csv");

    private BufferedReader detecterFichier(Path pPath) throws IOException {
        try {
            BufferedReader lecteur = Files.newBufferedReader(pPath, UTF_8);
            return lecteur;
        } catch (IOException ioEx) {
            throw new IOException("[Fichier]Lecture impossible : " + pPath, ioEx);
        }
    }

    private List<String> lireFichierCsv(Path pPathCsv) throws IOException {
        List<String> contenuCsv = new ArrayList<>();
        try (BufferedReader lecteur = detecterFichier(pPathCsv)) {
            String ligne;
            while ((ligne = lecteur.readLine()) != null) {
                contenuCsv.add(ligne);
            }
            return contenuCsv;
        }
    }

    private void afficherContenuFichierBrut(Path pPathCsv) throws IOException {
        List<String> contenu = lireFichierCsv(pPathCsv);
        contenu.stream().forEach(System.out::println);
    }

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
        // Assert :
        assertThatThrownBy(() ->
                lireFichierCsv(cheminCsvInexistant))
                .isInstanceOf(IOException.class)
                .hasMessageContaining("Lecture impossible")
                .hasCauseInstanceOf(NoSuchFileException.class);
    }

}
