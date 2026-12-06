// Imports chargés au démarrage de JShell (à lancer depuis la racine du projet) :
// .\mvnw.cmd clean test-compile
// jshell --class-path "target\classes;target\test-classes" imports.jsh
import fr.jardon.clubmailer.participant.*;
import fr.jardon.clubmailer.envoi.*;
import fr.jardon.clubmailer.csv.*;

// Fichier : imports.jsh (à la fin)
// Raccourci JShell : appelle LecteurParticipants.detecterSeparateur, qui n'est pas public.
String detecterSeparateur(Path pPath) throws Exception {
    var methode = LecteurParticipants.class.getDeclaredMethod("detecterSeparateur", Path.class);
    methode.setAccessible(true);
    return (String) methode.invoke(null, pPath);
}
//Méthode d'utilisation :

//powershell
//.\mvnw.cmd clean test-compile
//powershell
//.\mvnw.cmd -q dependency:build-classpath "-Dmdep.outputFile=target\classpath.txt"
//jshell --class-path "target\classes;target\test-classes;$(Get-Content target\classpath.txt)" imports.jsh

