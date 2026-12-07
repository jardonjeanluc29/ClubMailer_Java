package fr.jardon.clubmailer.participant;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;

public class VerificationEmailTest {

    @ParameterizedTest
    @MethodSource("fournirEmails")
    void validationEmail_Emails_RenvoieFormatEmailValideInvalide(String pEmail, FormatEmail pFormatEmailResult) {
        // Arrange :
        Validator pValidator = Validation.buildDefaultValidatorFactory().getValidator();
        VerificationEmail sut = new VerificationEmail(pValidator);
        Participant participant = new Participant(
                "01/01/2025 10:00",
                "Course Mock 5 Km",
                "101",
                "MOCKNOM1",
                "Alice",
                pEmail,
                Sexe.F,
                "01/01/2000",
                "0600000001",
                "0000001",
                "CLUB MOCK");
        // Act :
        FormatEmail formatEmailResultat = sut.validationEmail(participant);
        // Assert :
        assertThat(formatEmailResultat).isEqualTo(pFormatEmailResult);

    }

    private static Stream<Arguments> fournirEmails() {

        return Stream.of(
                Arguments.of("lkjdfg@exemple.com", FormatEmail.FORMAT_VALIDE),
                Arguments.of("lkjhsdfsdf.com", FormatEmail.FORMAT_INVALIDE),
                Arguments.of("@exemple.com", FormatEmail.FORMAT_INVALIDE),
                Arguments.of("alice@exemplecom", FormatEmail.FORMAT_INVALIDE),
                Arguments.of("exemple_exemple.com", FormatEmail.FORMAT_INVALIDE),
                Arguments.of("exemple@exemple@.com", FormatEmail.FORMAT_INVALIDE),
                Arguments.of("", FormatEmail.VIDE),
                Arguments.of("        ", FormatEmail.VIDE),
                Arguments.of("              exemple@exemplecom        ", FormatEmail.FORMAT_INVALIDE),
                Arguments.of("ex   emple@exemple.com", FormatEmail.FORMAT_INVALIDE),
                Arguments.of("   exemple@exemple.com", FormatEmail.FORMAT_VALIDE),
                Arguments.of("    exemple@exemple.com     ", FormatEmail.FORMAT_VALIDE),
                Arguments.of("exemple@exemplecom", FormatEmail.FORMAT_INVALIDE),
                Arguments.of("LEA@EXEMPLE.COM", FormatEmail.FORMAT_VALIDE),
                Arguments.of("exemple@exemple-exemple.com", FormatEmail.FORMAT_VALIDE),
                Arguments.of("exemple-exemple@exemple-exemple.com", FormatEmail.FORMAT_VALIDE),
                Arguments.of("exemple+exemple@exemple-exemple.com", FormatEmail.FORMAT_VALIDE),
                Arguments.of("exêmple@exemple-exemple.com", FormatEmail.FORMAT_INVALIDE),
                Arguments.of("exemple.exemple-exemple@exemple-exemple.com", FormatEmail.FORMAT_VALIDE)
        );
    }
}
