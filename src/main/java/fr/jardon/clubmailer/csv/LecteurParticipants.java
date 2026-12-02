package fr.jardon.clubmailer.csv;

import fr.jardon.clubmailer.participant.Participant;
import fr.jardon.clubmailer.participant.Sexe;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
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
            // Gestion du BOM UTF-8 qui décale la Lecture si il existe
            lecteur.mark(1); // On lui dis de mémoriser cette position
            if (lecteur.read() != 0xFEFF) {
                lecteur.reset();
            } // Si c'est pas un BOM UTF-8, on le ramène à sa position de départ, tout est ok.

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

    public ResultatLecture lirePath(Path pPath) throws IOException {
        CSVFormat cfgLecteur = CSVFormat.Builder.create(CSVFormat.DEFAULT)
                .setDelimiter(";")
                .setIgnoreEmptyLines(true)
                .setHeader()
                .setSkipHeaderRecord(true)
                .setTrim(true)
                .setIgnoreHeaderCase(true)
                .get();
        try (BufferedReader lecteurfichier = detecterFichier(pPath)) {
            try (CSVParser lecteurCsv = CSVParser.parse(lecteurfichier,cfgLecteur)) {
                List<Participant> listeParticipants = new ArrayList<Participant>();
                for (CSVRecord record : lecteurCsv) {
                    listeParticipants.add(new Participant(
                            record.get("date"),
                            record.get("epreuve"),
                            record.get("N° Bonnet"),
                            record.get("nom"),
                            record.get("prenom"),
                            record.get("email"),
                            Sexe.sexeDepuisTexte(record.get("sexe")),
                            record.get("Date de Naissance"),
                            record.get("mobile"),
                            record.get("N° de licence"),
                            record.get("club")
                    ));
                }
                int nombreDeLignesFichierBrut = listeParticipants.size();
                ResultatLecture resultatLecture = new ResultatLecture(listeParticipants,nombreDeLignesFichierBrut);
                return resultatLecture;
            }
        }
    }

    private void afficherContenuFichierBrut(Path pPathCsv) throws IOException {
        List<String> contenu = lireFichierCsv(pPathCsv);
        contenu.stream().forEach(System.out::println);
    }
}
