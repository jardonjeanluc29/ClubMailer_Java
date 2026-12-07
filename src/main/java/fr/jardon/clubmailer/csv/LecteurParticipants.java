package fr.jardon.clubmailer.csv;

import fr.jardon.clubmailer.participant.Participant;
import fr.jardon.clubmailer.participant.Sexe;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

import static java.nio.charset.StandardCharsets.UTF_8;

public class LecteurParticipants {
    private static final int NOMBRE_COLONNES_AU_DESSUS_DE = 4;

    private BufferedReader lecteurBuilder(Path pPath, Charset pEncodage) throws IOException {
        try {
            BufferedReader lecteur = Files.newBufferedReader(pPath, pEncodage);
            lecteur.mark(1); // On lui dis de mémoriser cette position
            if (lecteur.read() != 0xFEFF) {
                lecteur.reset();
            } // Si c'est pas un BOM UTF-8, on le ramène à sa position de départ, tout est ok.
            return lecteur;
        } catch (IOException ioEx) {
            throw new IOException("[Fichier]Lecture impossible : " + pPath, ioEx);
        }
    }

    static Charset detecterEncodage(Path pPath) throws IOException {
        CharsetDecoder decoderUtf8 = UTF_8.newDecoder()
                .onMalformedInput(CodingErrorAction.REPORT)
                .onUnmappableCharacter(CodingErrorAction.REPORT);
        try (InputStreamReader lecteur = new InputStreamReader(Files.newInputStream(pPath), decoderUtf8)) {
            lecteur.readAllLines();
            return StandardCharsets.UTF_8;
        } catch (CharacterCodingException charEx) {
            return Charset.forName("Windows-1252");
        } catch (IOException ioEx) {
            throw new IOException("[Fichier]Lecture impossible : " + pPath, ioEx);
        }
    }

    static String detecterSeparateur(Path pPath, Charset pEncodage) throws IOException {
        try (BufferedReader lecteur = Files.newBufferedReader(pPath, pEncodage)) {
            String premiereLigne = lecteur.readLine();
            if (premiereLigne == null) {
                throw new IllegalArgumentException("[Fichier] Impossible de lire le fichier : fichier vide");
            }
            String[] pointvirgule = premiereLigne.split(";");

            if (pointvirgule.length > NOMBRE_COLONNES_AU_DESSUS_DE) {
                return ";";
            }
            String[] tabulation = premiereLigne.split("\t");
            if (tabulation.length > NOMBRE_COLONNES_AU_DESSUS_DE) {
                return "\t";
            }
            throw new IllegalArgumentException("[Fichier]Délimiteur inconnu.");
        }
    }

    public List<String> lireFichierCsv(Path pPathCsv) throws IOException {
        List<String> contenuCsv = new ArrayList<>();
        Charset encodage = detecterEncodage(pPathCsv);                           // ← ligne AJOUTÉE
        try (BufferedReader lecteur = lecteurBuilder(pPathCsv, encodage)) {
            String ligne;
            while ((ligne = lecteur.readLine()) != null) {
                contenuCsv.add(ligne);
            }
            return contenuCsv;
        }
    }

    public ResultatLecture lirePath(Path pPath) throws IOException {
        int lignesRetirees = 0;

        Charset encodage = detecterEncodage(pPath);
        try (BufferedReader lecteurfichier = lecteurBuilder(pPath, encodage)) {
            String delimiter = detecterSeparateur(pPath, encodage);
            CSVFormat cfgLecteur = CSVFormat.Builder.create(CSVFormat.DEFAULT)
                    // On appelle la méthode directement pour donnée la valeur du séparateur/ délimiteur
                    .setDelimiter(delimiter)
                    .setIgnoreEmptyLines(false)
                    .setHeader()
                    .setSkipHeaderRecord(true)
                    .setTrim(true)
                    .setIgnoreHeaderCase(true)
                    .setAllowMissingColumnNames(true)
                    .get();
            try (CSVParser lecteurCsv = CSVParser.parse(lecteurfichier, cfgLecteur)) {
                // Detecter Headers MVP Manquant :
                Map<String, Integer> headers = lecteurCsv.getHeaderMap();
                VerificateurHeader verificateurHeader = new VerificateurHeader(headers);
                Map<Colonnes, String> headersConformes = verificateurHeader.headersBuilder();

                List<Participant> listeParticipants = new ArrayList<Participant>();
                for (CSVRecord record : lecteurCsv) {
                    // Suppression lignes vides
                    if (ligneEstVide(record)) {
                        lignesRetirees++;
                        continue;
                    }
                    // Suppression lignes d'entêtes répétées
                    if (ligneEnteteRepetee(headersConformes, record)) {
                        lignesRetirees++;
                        continue;
                    }

                    listeParticipants.add(new Participant(
                            lireCaseRecord(record, headersConformes, Colonnes.DATE),
                            lireCaseRecord(record, headersConformes, Colonnes.EPREUVE),
                            lireCaseRecord(record, headersConformes, Colonnes.BONNET),
                            lireCaseRecord(record, headersConformes, Colonnes.NOM),
                            lireCaseRecord(record, headersConformes, Colonnes.PRENOM),
                            lireCaseRecord(record, headersConformes, Colonnes.EMAIL),
                            Sexe.sexeDepuisTexte(lireCaseRecord(record, headersConformes, Colonnes.SEXE)),
                            lireCaseRecord(record, headersConformes, Colonnes.DATE_NAISSANCE),
                            lireCaseRecord(record, headersConformes, Colonnes.MOBILE),
                            lireCaseRecord(record, headersConformes, Colonnes.LICENCE),
                            lireCaseRecord(record, headersConformes, Colonnes.CLUB)
                    ));
                }
                int nombreDeLignesFichierBrut = listeParticipants.size() + lignesRetirees;
                ResultatLecture resultatLecture = new ResultatLecture(listeParticipants, nombreDeLignesFichierBrut, encodage, delimiter);
                return resultatLecture;
            }
        }
    }

    private void afficherContenuFichierBrut(Path pPathCsv) throws IOException {
        List<String> contenu = lireFichierCsv(pPathCsv);
        contenu.stream().forEach(System.out::println);
    }

    static String lireCaseRecord(CSVRecord pLigneRecord, Map<Colonnes, String> pMapHeaders, Colonnes pConstanteColonne) {
        // Ici j'interroge le dictionnaire pour trouver une ligne de la map
        String nomColonne = pMapHeaders.get(pConstanteColonne);
        if (nomColonne != null && pLigneRecord.isMapped(nomColonne)) {
            String caseRecord = pLigneRecord.get(nomColonne);
            if (caseRecord != null && !caseRecord.isBlank()) {
                return caseRecord;
            }
        }
        return null;
    }

    static boolean ligneEstVide(CSVRecord pLigneRecord) {
        for (String caseRecord : pLigneRecord) {
            if (caseRecord != null && !caseRecord.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    static boolean ligneEnteteRepetee(Map<Colonnes, String> pMapHeaderFichierSource, CSVRecord pLigneRecord) {
        List<String> ligneEnteteFichier = pMapHeaderFichierSource.values()
                .stream()
                .map(libelleRecordFichier -> libelleRecordFichier.toLowerCase(Locale.ROOT))
                .toList();
        List<String> ligneEnteteRecuperee = new ArrayList<>();
        for (String caseRecord : pLigneRecord) {
            if (ligneEnteteFichier.contains(caseRecord.toLowerCase(Locale.ROOT))) {
                ligneEnteteRecuperee.add(caseRecord.toLowerCase(Locale.ROOT));
            }
        }
        if (ligneEnteteRecuperee.containsAll(ligneEnteteFichier)) {
            return true;
        }
        return false;
    }
}
