package fr.jardon.clubmailer.csv;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static java.nio.charset.StandardCharsets.UTF_8;

public class LecteurParticipants {

    private BufferedReader detecterFichier(Path pPath) throws IOException {
        try {
            BufferedReader lecteur = Files.newBufferedReader(pPath, UTF_8);
            return lecteur;
        } catch (IOException ioEx) {
            throw new IOException("[Fichier]Lecture impossible : " + pPath, ioEx);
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

    private void afficherContenuFichierBrut(Path pPathCsv) throws IOException {
        List<String> contenu = lireFichierCsv(pPathCsv);
        contenu.stream().forEach(System.out::println);
    }
}
