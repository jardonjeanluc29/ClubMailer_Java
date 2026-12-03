package fr.jardon.clubmailer.csv;

import javax.swing.text.html.Option;
import java.util.*;

public class VerificateurHeader {

    private final Map<String, Integer> headers;

    VerificateurHeader(Map<String, Integer> pHeaders) {
        this.headers = pHeaders;
    }

    Map<Colonnes, String> headersBuilder() {
        List<String> headersManquant = new ArrayList<>();
        Map<Colonnes, String> mapHeadersResult = new HashMap<>();
        for (Colonnes colonne : Colonnes.values()) {
            Optional<String> testColonne = colonne.verifierLibellesPresent(headers);
            if (testColonne.isEmpty() && colonne.boolHeaderMvp()) {
                headersManquant.add(colonne.name());
            }
            if (testColonne.isPresent()) {
                mapHeadersResult.put(colonne, testColonne.get());
            }
        }
        if (!headersManquant.isEmpty()) { throw new IllegalArgumentException("[Fichier] Un ou plusieurs headers est manquant : " + String.join(",", headersManquant));}
        return mapHeadersResult;
    }
}
