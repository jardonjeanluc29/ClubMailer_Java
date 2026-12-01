package fr.jardon.clubmailer.csv;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class LectureFichierTest {

    private static final String cheminFichierTest = "src/test/resources/fixtures/format_a_valide.csv";
    //String cheminFichierTest = "src/test/resources/fixtures/format_a_sans_licence.csv";
    //String cheminFichierTest = "src/test/resources/fixtures/format_b_entetes_repetes.csv";
    //String cheminFichierTest = "src/test/resources/fixtures/format_b_valide.csv";
    //String cheminFichierTest = "src/test/resources/fixtures/format_inconnu_virgule.csv";
    public static Path classPathCsv = Path.of(cheminFichierTest);

        public BufferedReader detecterFichier(Path pPath) throws IOException {
            try {
                BufferedReader lecteur = Files.newBufferedReader(pPath, StandardCharsets.UTF_8);
                return lecteur;
            } catch (IOException ioEx) {
                throw new IOException("[Fichier]Fichier Inexistant", ioEx);
            }
        }

        public List<String> lireFichierCsv(Path pPathCsv) throws IOException {
            List<String> contenuCsv = new ArrayList<>();
            try (BufferedReader lecteur = detecterFichier(pPathCsv)) {
                String ligne;
                while ((ligne = lecteur.readLine()) != null) {
                    contenuCsv.add(ligne);
                }
                return contenuCsv;
            }
        }

        public void afficherContenuFichierBrut(Path pPathCsv) throws IOException {
            List<String> contenu = lireFichierCsv(pPathCsv);
            contenu.stream().forEach(System.out::println);
        }


}
