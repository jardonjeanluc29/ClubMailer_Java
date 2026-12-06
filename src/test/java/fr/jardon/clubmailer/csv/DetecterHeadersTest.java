package fr.jardon.clubmailer.csv;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static java.util.Map.entry;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class DetecterHeadersTest {

    @Test
    // headersBuilder construit un header conforme en vérifiant présence headers MVP et ignore les headers manquants optionnels : ici Date de Naissance
    void headersBuilder_format_a_sans_date_naissance_renvoieHeadersETDateDeNaissanceAbsente() {
        // Arrange :
        Map<String, Integer> mapHeaders = Map.ofEntries(
                entry("Date",1),
                entry("Epreuve",2),
                entry("N° Bonnet",3),
                entry("Nom",4),
                entry("Prenom",5),
                entry("Email",6),
                entry("Sexe",7),
                entry("Mobile",8),
                entry("N° de licence",9),
                entry("Club",10)
        );
        // Act :
        VerificateurHeader sut = new VerificateurHeader(mapHeaders);
        Map<Colonnes, String> resultat = sut.headersBuilder();
        // Assert :
        assertThat(resultat).containsEntry(Colonnes.NOM, "Nom")
                            .containsEntry(Colonnes.PRENOM, "Prenom")
                            .containsEntry(Colonnes.LICENCE, "N° de licence");
        assertThat(resultat.get(Colonnes.DATE_NAISSANCE)).isBlank(); // optionnel
        assertThat(resultat).doesNotContainKey(Colonnes.DATE_NAISSANCE);
    }

    @Test
   // headersBuilder construit un header conforme (vérifiant headers MVP & ignore headers optionnels) : ici Licence est absent donc renvoie Exception
    void headersBuilder_format_a_sans_licence_renvoieIllegalArgumentException() {
        // Arrange :
        Map<String, Integer> mapHeaders = Map.ofEntries(
                entry("Date",1),
                entry("Epreuve",2),
                entry("N° Bonnet",3),
                entry("Nom",4),
                entry("Prenom",5),
                entry("Email",6),
                entry("Sexe",7),
                entry("Date de Naissance",8),
                entry("Mobile",9),
                entry("Club",10)
        );
        // Act :
        VerificateurHeader sut = new VerificateurHeader(mapHeaders);
        // Assert :
        assertThatThrownBy(() -> sut.headersBuilder()).isExactlyInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("headers est manquant")
                .hasMessageContaining(Colonnes.LICENCE.name());

    }


}
