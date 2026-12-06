package fr.jardon.clubmailer.csv;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static fr.jardon.clubmailer.csv.LecteurParticipants.lireCaseRecord;
import static java.util.Map.entry;
import static org.assertj.core.api.Assertions.assertThat;

public class LireCaseRecordTest {

    @Test
    void lireCaseRecord_format_a_valide_renvoieCaseRecord() throws IOException {
        // Arrange :
        String entetesCsv = "Date;Epreuve;N° Bonnet;Nom;Prenom;Email;Sexe;Date de Naissance;Mobile;N° de licence;Club";
        String ligneDonnees = "01/01/2025 10:00;Course Mock 5 Km;101;MOCKNOM1;Alice;alice.mock1@example.com;F;01/01/2000;0600000001;0000001;CLUB MOCK";
        String contenuCsv = entetesCsv + "\n" + ligneDonnees;

        CSVFormat cfgLecteur = CSVFormat.Builder.create(CSVFormat.DEFAULT)
                .setDelimiter(";")
                .setIgnoreEmptyLines(true)
                .setHeader()
                .setSkipHeaderRecord(true)
                .setTrim(true)
                .setIgnoreHeaderCase(true)
                .setAllowMissingColumnNames(true)
                .get();

        Map<Colonnes, String> mapHeadersConforme = Map.ofEntries(
                entry(Colonnes.DATE, "Date"),
                entry(Colonnes.EPREUVE, "Epreuve"),
                entry(Colonnes.BONNET, "N° Bonnet"),
                entry(Colonnes.NOM, "Nom"),
                entry(Colonnes.PRENOM, "Prenom"),
                entry(Colonnes.EMAIL, "Email"),
                entry(Colonnes.SEXE, "Sexe"),
                entry(Colonnes.DATE_NAISSANCE, "Date de Naissance"),
                entry(Colonnes.MOBILE, "Mobile"),
                entry(Colonnes.LICENCE, "N° de licence"),
                entry(Colonnes.CLUB, "Club")

        );
        List<String> resultatAttendu = List.of(ligneDonnees.split(";"));

        // Act :
        CSVRecord record = CSVParser.parse(contenuCsv, cfgLecteur).getRecords().get(0);

        List<String> resultat = Arrays.stream(Colonnes.values())
                .map(colonne -> lireCaseRecord(record, mapHeadersConforme, colonne))
                .toList();
        // Assert :
        assertThat(resultat).containsExactlyElementsOf(resultatAttendu);
    }

    @Test
    void lireCaseRecord_format_a_sans_colonne_date_de_naissance_sans_valeur_mobile_renvoieCasesNull() throws IOException {
        // Arrange :


        String entetesCsv = "Date;Epreuve;N° Bonnet;Nom;Prenom;Email;Sexe;Mobile;N° de licence;Club";
        String ligneDonnees = "01/01/2025 10:00;Course Mock 5 Km;101;MOCKNOM1;Alice;alice.mock1@example.com;F;;0000001;CLUB MOCK";
        String contenuCsv = entetesCsv + "\n" + ligneDonnees;

        CSVFormat cfgLecteur = CSVFormat.Builder.create(CSVFormat.DEFAULT)
                .setDelimiter(";")
                .setIgnoreEmptyLines(true)
                .setHeader()
                .setSkipHeaderRecord(true)
                .setTrim(true)
                .setIgnoreHeaderCase(true)
                .setAllowMissingColumnNames(true)
                .get();

        Map<Colonnes, String> mapHeadersConforme = Map.ofEntries(
                entry(Colonnes.DATE, "Date"),
                entry(Colonnes.EPREUVE, "Epreuve"),
                entry(Colonnes.BONNET, "N° Bonnet"),
                entry(Colonnes.NOM, "Nom"),
                entry(Colonnes.PRENOM, "Prenom"),
                entry(Colonnes.EMAIL, "Email"),
                entry(Colonnes.SEXE, "Sexe"),
                entry(Colonnes.MOBILE, "Mobile"),
                entry(Colonnes.LICENCE, "N° de licence"),
                entry(Colonnes.CLUB, "Club")

        );

        // Act :
        CSVRecord record = CSVParser.parse(contenuCsv, cfgLecteur).getRecords().get(0);

        // Assert :
        assertThat(lireCaseRecord(record, mapHeadersConforme, Colonnes.DATE_NAISSANCE)).isNull();
        assertThat(lireCaseRecord(record, mapHeadersConforme, Colonnes.LICENCE)).isEqualTo("0000001");
        assertThat(lireCaseRecord(record, mapHeadersConforme, Colonnes.MOBILE)).isNull();
    }
}
