package fr.jardon.clubmailer.csv;

import fr.jardon.clubmailer.participant.Participant;
import fr.jardon.clubmailer.participant.Sexe;
import jakarta.validation.constraints.Email;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static java.nio.charset.StandardCharsets.UTF_8;

public class LecteurParticipants {

    static final String DATE_COLONNE = "date";
    static final String EPREUVE_COLONNE = "epreuve";
    static final String BONNET_COLONNE = "N° Bonnet";
    static final String NOM_COLONNE = "nom";
    static final String PRENOM_COLONNE = "prenom";
    static final String EMAIL_COLONNE = "email";
    static final String SEXE_COLONNE = "sexe";
    static final String DATE_NAISSANCE_COLONNE = "Date de Naissance";
    static final String MOBILE_COLONNE = "mobile";
    static final String LICENCE_COLONNE = "N° de licence";
    static final String CLUB_COLONNE = "club";
    static final List<String> COLONNE_MVP = List.of(EPREUVE_COLONNE, NOM_COLONNE, PRENOM_COLONNE, EMAIL_COLONNE, LICENCE_COLONNE);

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

    public void detecterHeaderManquantMVP(Map<String, Integer> pMap) {
        List<String> headerManquantMVP = new ArrayList<>();
            for (String colonne : COLONNE_MVP) {
                if (!pMap.containsKey(colonne)) {
                    headerManquantMVP.add(colonne);
                }
            }
            if (!headerManquantMVP.isEmpty()) { throw new IllegalArgumentException("[Fichier] Un ou plusieurs headers est manquant : " + String.join(",", headerManquantMVP)); }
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
                .setAllowMissingColumnNames(true)
                .get();

        try (BufferedReader lecteurfichier = detecterFichier(pPath)) {
            try (CSVParser lecteurCsv = CSVParser.parse(lecteurfichier, cfgLecteur)) {
                // Detecter Headers MVP Manquant :
                Map<String, Integer> headers= lecteurCsv.getHeaderMap();
                detecterHeaderManquantMVP(headers);

                List<Participant> listeParticipants = new ArrayList<Participant>();
                for (CSVRecord record : lecteurCsv) {
                    listeParticipants.add(new Participant(
                            record.get(DATE_COLONNE),
                            record.get(EPREUVE_COLONNE),
                            record.get(BONNET_COLONNE),
                            record.get(NOM_COLONNE),
                            record.get(PRENOM_COLONNE),
                            record.get(EMAIL_COLONNE),
                            Sexe.sexeDepuisTexte(record.get(SEXE_COLONNE)),
                            record.get(DATE_NAISSANCE_COLONNE),
                            record.get(MOBILE_COLONNE),
                            record.get(LICENCE_COLONNE),
                            record.get(CLUB_COLONNE)
                    ));
                }
                int nombreDeLignesFichierBrut = listeParticipants.size();
                ResultatLecture resultatLecture = new ResultatLecture(listeParticipants, nombreDeLignesFichierBrut);
                return resultatLecture;
            }
        }
    }

    private void afficherContenuFichierBrut(Path pPathCsv) throws IOException {
        List<String> contenu = lireFichierCsv(pPathCsv);
        contenu.stream().forEach(System.out::println);
    }
}
