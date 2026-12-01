# Avancement — ClubMailer Java (Spring Boot)

Ce fichier n'est **pas** le cadre pédagogique (ça, c'est le skill `tuteur-java-clubmailer` + `CLAUDE.md`). C'est la **mémoire courte du projet** : où on en est concrètement, pour reprendre sans perdre de temps après avoir relancé l'IDE ou une session Claude Code.

**Règle pour Claude Code : lire ce fichier en tout début de session. Le mettre à jour (section « Dernier état ») avant la fin d'une session de travail, ou dès que Jean-Luc le demande (« mets à jour l'avancement »).**

⚠️ Ce fichier est suivi par Git et partira sur des dépôts publics : **jamais de données personnelles ni de secret** (ni nom, ni email, ni téléphone tirés du vrai export ; seulement des types et des nombres, ou des valeurs inventées en `@example.com`).

## Dernier état (à mettre à jour à chaque session)

- **27/11/2026 — Projet pas encore créé.** Skill `tuteur-java-clubmailer`, `CLAUDE.md`, ce fichier et un modèle de `.gitignore` préparés. **Prochain : ouverture du Module 0** (vérifier le JDK et IntelliJ, créer le projet avec Spring Initializr, déposer `CLAUDE.md`, `AVANCEMENT.md` et `.gitignore` à la racine, premier commit après vérification RGPD).

- **28/11/2026 — Reprise : toujours pas de projet.** Le dossier `clubmailer-java` n'existe pas ; seul le dossier de préparation `ClubMailer-Java-kit` est là (pas un dépôt Git). Constaté sur le poste : JDK 25.0.2 (`java`, `javac`, `JAVA_HOME` d'accord) et Git 2.52.0 présents. Distribution du JDK et édition d'IntelliJ : à vérifier au Module 0. **Prochain : ouverture du Module 0.**

- **28/11/2026 — Reprise après relance d'IntelliJ.** Résultat donné par Jean-Luc : Temurin `jdk-25.0.5.10002-hotspot` (attendu). `JAVA_HOME` machine d'accord. Dans le terminal de la session Claude Code (lancée depuis IntelliJ, projet kit), `JAVA_HOME` et `java` pointent encore sur Oracle 25.0.2 ; cause probable (non vérifiée) : JDK du projet ouvert, car le seul JDK déclaré dans IntelliJ (« 25 ») est l'Oracle. À l'étape 2.2 : choisir Temurin comme JDK du nouveau projet. Dossier `clubmailer-java` pas encore créé.

- **28/11/2026 — Reprise (« reprends ») : projet Maven vide créé** dans `%USERPROFILE%\IdeaProjects\clubmail-java` (`pom.xml` `fr.jardon:clubmail-java`, Java 25 ; classe d'exemple `src/main/java/fr/jardon/Main.java` ; JDK du projet `temurin-25`). Dans le terminal, `java` et `JAVA_HOME` pointent maintenant sur Temurin 25.0.5.1. Écarts : nom `clubmail-java` au lieu de `clubmailer-java` (à trancher) ; `.gitignore` = modèle IntelliJ sans les règles RGPD ; `SKILL-tuteur-java-clubmailer.md` présent à la racine (à sortir avant tout Git) ; dossier `ClubMailer-Java-kit` absent de `IdeaProjects`. Pas de dépôt Git. Non lancé : compilation. **Prochain : trancher le nom, puis étape 2.3.**

- **28/11/2026 — Reprise (« reprends ») : dossier renommé en `clubmailer-java`**, nom conforme à la décision. Restent à l'ancien nom `clubmail-java` : `artifactId` dans `pom.xml` et module dans `.idea/compiler.xml` ; `.idea/clubmailer-java.iml` (créé à 09:37) ne déclare aucun dossier source Maven précis (à revoir après rechargement Maven dans IntelliJ). Vérifié dans le terminal : Temurin 25.0.5.1, `JAVA_HOME` d'accord ; `mvn` absent du `Path`. Dossiers `.mvn/`, `src/main/resources/`, `src/test/java/` vides. Pas de dépôt Git ; aucun `.csv`, journal ni fichier de secrets dans le projet ; pas de `.claude/settings.json`. Non lancé : compilation. **Prochain : `artifactId`, puis étape 2.3.**

- **28/11/2026 — Reprise (« reprends ») : `artifactId` corrigé** (`clubmailer-java` dans `pom.xml`, relu). Le `pom.xml` ne contient pas encore Spring Boot. `.idea/compiler.xml` déclare toujours le module `clubmail-java` et `.idea/clubmailer-java.iml` ne nomme aucun dossier source (cause probable, non vérifiée : Maven pas rechargé dans IntelliJ). Vérifié : Temurin 25.0.5.1, `JAVA_HOME` d'accord, `mvn` absent du `Path`, aucune variable `CLUBMAILER_*` ni `SPRING_*`, pas de dépôt Git, aucun `.csv`, journal ni fichier de secrets. `SKILL-tuteur-java-clubmailer.md` toujours à la racine. Non lancé : compilation. **Prochain : étape 2.3, ajouter Spring Boot au `pom.xml`.**

- **28/11/2026 — Vérification complète (session Claude web, dossier relu sur le disque).** `SKILL-tuteur-java-clubmailer.md` **sorti du projet** : déplacé dans `%USERPROFILE%\IdeaProjects\ClubMailer-Java-kit\` (ancienne version du 27/11, contient le profil et les adresses : ne jamais le remettre dans le projet ; la version à jour du skill est celle du compte Claude). `.idea/compiler.xml` déclare désormais le module `clubmailer-java` (corrigé par IntelliJ à 08:42) : écart précédent levé. `.idea/clubmailer-java.iml` sans dossier source : normal, car `.idea/misc.xml` active `ExternalStorageConfigurationManager` (IntelliJ range la description du module Maven hors de `.idea/`) ; à confirmer en voyant `src/main/java` en bleu dans IntelliJ. JDK du projet : `temurin-25` (`.idea/misc.xml`). `pom.xml` relu : `fr.jardon:clubmailer-java:1.0-SNAPSHOT`, Java 25, pas encore Spring Boot. Spring Boot 4.2.0 sorti le 19/11/2026 (source secondaire endoflife.ai) : version à confirmer sur Maven Central au moment d'écrire le `pom.xml`. À traiter à l'étape 2.5 : ajouter au `.gitignore` les règles RGPD et `.idea/workspace.xml` (réglages personnels d'IntelliJ). Toujours pas de dépôt Git, aucun `.csv`, journal ni secret. Non lancé : compilation. **Prochain : étape 2.3 en mode « guide », Spring Boot dans le `pom.xml`, écrit par Jean-Luc.**

- **28/11/2026 — Reprise (« reprends guide »).** Fichiers relus : `pom.xml` (pas encore Spring Boot), `Main.java`, `.gitignore` (inchangé, sans règles RGPD), `.idea/compiler.xml`, `.idea/misc.xml`. Vérifié : Temurin 25.0.5.1, `JAVA_HOME` d'accord, `mvn` absent du `Path`, aucune variable `CLUBMAILER_*` ni `SPRING_*`, pas de dépôt Git, aucun `.csv`, journal ni fichier de secrets. Aucun écart avec l'avancement. Spring Boot 4.2.0 confirmé sur Maven Central (`<release>` de `spring-boot-starter-parent`). Étape 2.3 découpée : 2.3a parent et `java.version` (▶️), 2.3b dépendances, 2.3c plugin Spring Boot, 2.3d classe de démarrage, 2.3e `application.yml`. **Prochain : Jean-Luc écrit 2.3a dans `pom.xml`.**

- **28/11/2026 — Fin de l'étape 2.** Projet Spring Boot 4.2.0 écrit par Jean-Luc (`pom.xml`, `ClubMailerApplication.java`, `application.yml`, `.gitignore`), Maven Wrapper généré. Vérifié : `.\mvnw.cmd -q compile` code 0. Pas encore de tests, application jamais lancée, pas de dépôt Git. **Prochain : étape 3 (lire la structure du projet).**

- **28/11/2026 — Fin de l'étape 3.** Structure, `pom.xml` et classe de démarrage relus et expliqués. À revoir à l'occasion : les trois actions de `@SpringBootApplication`, rôle du parent (versions) contre rôle d'un *starter* (code). Prévision de Jean-Luc à vérifier à l'étape 4 : l'application lancée s'arrête seule avec le code 0. **Prochain : étape 4 (compiler, tester, lancer).**

- **28/11/2026 — Fin de l'étape 4.** `clean compile`, `clean verify` et `spring-boot:run` réussis ; aucun test écrit (premiers tests au Module 3) ; l'application démarre et s'arrête seule (pas de serveur web). Part du code `.java` écrite par Claude : 0. **Prochain : étape 5 (Git : adresse de travail, vérification RGPD, premier commit).**

- **28/11/2026 — Reprise (« reprends ») : premier commit fait** (`30307cf`, branche `main`, 9 fichiers, adresse de travail pour l'auteur et le validateur). Vérifié : aucun fichier non commité avant cette mise à jour ; dans le commit, aucun nom de compte Windows ou d'ancien compte, aucune adresse email complète, aucun numéro de téléphone ; `.\mvnw -q compile` code 0 (lancé par Claude) ; Temurin 25.0.5.1 ; aucune variable `CLUBMAILER_*` ni `SPRING_*` ; `mvnw` enregistré comme exécutable (`100755`). Écart : dépôts distants `origin` et `cicd` déjà déclarés (prévus au Module 6) ; aucune référence distante locale, donc aucun envoi constaté. Les adresses de `cicd` n'utilisent pas les alias SSH et le propriétaire GitHub diffère de la convention (voir « Ménage »). **Prochain : corriger `cicd` avant tout `git push`, question de fin de Module 0, puis ouverture du Module 1.**

- **29/11/2026 — Question de fin de Module 0** : première réponse à revoir (le parent présenté comme une bibliothèque nécessaire au *starter*) ; correction expliquée, nouvelle question posée. Jean-Luc s'occupe lui-même des dépôts distants Git. **Prochain : réponse à la nouvelle question, puis ouverture du Module 1.**

- **29/11/2026 — Module 0 terminé.** Réponses de Jean-Luc justes (sans parent : versions manquantes ; sans `spring-boot-starter` : pas de `SpringApplication.run`). Vérifié : `.\mvnw clean verify` code 0 (lancé par Claude, aucun test), 9 lignes `.java`, aucune écrite par Claude. `AVANCEMENT.md` modifié, pas encore commité. Dépôts distants : gérés par Jean-Luc, non revérifiés. **Prochain : ouverture du Module 1 (Java moderne).**

- **29/11/2026 — Module 1 ouvert** (carte des notions, comparaisons, plan présentés). Aucun code écrit. **Prochain : étape 1 (`var` et `List.of` dans JShell).**

- **29/11/2026 — Étape 1 du Module 1 validée** (à revoir : une déclaration refusée ne crée aucune variable). **Prochain : étape 2, Jean-Luc écrit `participant/Participant.java`.**

- **29/11/2026 — Reprise (« reprends »).** Code relu. `.\mvnw.cmd -q clean verify` code 0 (lancé par Claude, aucun test). `participant/ResultatEmail.java` présent : classe vide, pas encore une énumération. `envoi/ModeleConfirmation.java` : restent `final` sur la classe et la virgule après l'email. Historique Git différent de ce qui était noté : deux commits (`e175c10`, `0d0f06d`), auteur et adresse de travail corrects ; aucune référence distante locale. Les trois fichiers Java du Module 1 ne sont pas encore commités (prévu à l'étape 7). Vérification RGPD sans résultat (fichiers et historique local). Temurin 25.0.5.1, `JAVA_HOME` d'accord, aucune variable `CLUBMAILER_*` ni `SPRING_*`. **Prochain : étape 4, faire de `FormatEmail` une énumération, puis `switch` en expression.**

- **29/11/2026 — Module 1 terminé, puis pause.** `.\mvnw.cmd -q clean verify` code 0 (aucun test avant le Module 3). `ResultatEnvoi.java` commité par Jean-Luc (`a970c66`, présent sur les références locales `origin/main` et `cicd/main`). Dernier commit (`AVANCEMENT.md` seul) fait par Claude à la demande de Jean-Luc ; **non poussé** (le `git push` reste à Jean-Luc). Part du code écrite par Claude : 18 lignes sur 62. À revoir : `map` et `toList()`, casse des noms de méthodes, `Optional` en type de retour et pas en composant, `||` dans un filtre. Améliorations facultatives : `"non renseigné"` dans `ModeleConfirmation.corps`, `INVALIDE` → `FORMAT_INVALIDE` (à faire au plus tard au Module 2). **Prochain : ouverture du Module 2 (modéliser un participant).**

- **30/11/2026 — Reprise (« reprends »).** Code relu, conforme à la fin du Module 1. `.\mvnw.cmd -q clean verify` code 0 (lancé par Claude, aucun test) ; Temurin 25.0.5.1, `JAVA_HOME` d'accord ; aucune variable `CLUBMAILER_*` ni `SPRING_*`. Levé dans `ResultatEnvoi.java` : `resume`, noms des composants, import inutile ; `final` et virgule dans `ModeleConfirmation.java`. Reste : `INVALIDE` → `FORMAT_INVALIDE`. Commit `9e05255` toujours non poussé (références locales). Vérification RGPD des fichiers suivis (nom des anciens comptes, emails hors `@example.com`, téléphones) : rien trouvé. Part du code écrite par Claude : 18 lignes sur 62. **Prochain : ouverture du Module 2.**

- **30/11/2026 — Module 2 ouvert** (pourquoi, notions, comparaisons, livrable, plan présentés ; étape 1 détaillée). Aucun code écrit. **Prochain : étape 1, Jean-Luc ajoute `spring-boot-starter-validation` au `pom.xml`.**

- **30/11/2026 — Reprise (« reprends ») pendant l'étape 5 du Module 2.** `.\mvnw.cmd -q clean verify` **en échec** (code 1, lancé par Claude) : `VerificationEmail.java` ligne 25, `')' expected`. Autres constats dans ce fichier : import `javax.xml.validation.Validator` au lieu de celui de `jakarta.validation` (masqué par une conversion de type ligne 13) ; `Validator` créé dans le constructeur et non reçu par lui ; test `isBlank()` placé avant `isEmpty()`, donc `VIDE` jamais renvoyé ; email `null` non géré ; `validate` appelée sur le texte et utilisée comme un booléen. Écart : dans `Participant.java`, `date` et `bonnet` sont en commentaire. Git : branche `module2`, au même commit `02641b2` que `main` ; étapes 1 à 5 non commitées ; `Sexe.java` et `VerificationEmail.java` indexés puis modifiés ; `02641b2` absent des références locales `origin/main` et `cicd/main`. Temurin 25.0.5.1, `JAVA_HOME` d'accord, aucune variable `CLUBMAILER_*` ni `SPRING_*`. Vérification RGPD (fichiers suivis et historique local : anciens comptes, emails hors `@example.com`, téléphones, auteurs, fichiers sensibles) : rien trouvé. **Prochain : étape 5, Jean-Luc corrige `VerificationEmail.java`.**

- **30/11/2026 — Module 2 terminé.** `.\mvnw.cmd -q clean verify` code 0 sur `3cf47cb` (lancé par Claude, aucun test). Commits faits par Jean-Luc, arbre de travail propre avant cette mise à jour ; `ResultatEmail` renommé `FormatEmail`, `ResultatSexe` renommé `Sexe` (le renommage d'IntelliJ a aussi remplacé des noms dans les anciennes entrées de ce fichier). Références locales : `origin/module2` et `cicd/main` sur `3cf47cb`, `origin/main` sur `a970c66` ; branche locale `module3` créée. Vérification RGPD de l'historique local : rien trouvé. Reste ouvert, reporté au Module 3 : `Sexe.depuisTexte` lève une exception sur un texte comme « Homme » ; `@Email` accepte une adresse sans point dans le domaine. Facultatif : commentaire long de `VerificationEmail`. À noter : le commit `925d73b` renomme `FormatEmail.java` avant le contenu (compilation non vérifiée commit par commit). **Prochain : ouverture du Module 3 (lire l'export CSV, premiers tests).**

- **01/12/2026 — Reprise (« reprends »).** Code relu, aucun changement depuis `3cf47cb` hors `AVANCEMENT.md`. `.\mvnw.cmd -q clean verify` code 0 (lancé par Claude, aucun test) ; Temurin 25.0.5.1, `JAVA_HOME` d'accord ; aucune variable `CLUBMAILER_*` ni `SPRING_*` ; pas de `.claude/settings.json`. Branche `module3` au commit `38a65e7`, présent sur la référence locale `origin/module3` ; `cicd/main` sur `3cf47cb`, `origin/main` sur `a970c66`. `src/test/java` vide, dossier des fixtures pas encore créé. Vérification RGPD (fichiers suivis, historique local, auteurs, fichiers sensibles) : rien trouvé. Part du code écrite par Claude : 11 lignes sur 120. Écart ajusté : « Fichiers clés » citait encore `ResultatEmail.java`. **Prochain : ouverture du Module 3.**

- **01/12/2026 — Module 3 ouvert** (pourquoi, notions, comparaisons, livrable, plan présentés ; étape 1 détaillée). Aucun code écrit. **Prochain : étape 1, Jean-Luc écrit `src/test/java/fr/jardon/clubmailer/participant/SexeTest.java`.**

## Plan en cours

**Module 3 — Lire l'export CSV, avec les tests dès le départ** (ouvert le 01/12/2026, mode « guide »)

- **Objectif final** : un `LecteurParticipants` qui lit les formats A et B de l'export, refuse un format inconnu avec un message clair, couvert par des tests JUnit sur de faux CSV, avec `.\mvnw.cmd verify` vert.
- ✅ Étape 1 : premier test JUnit (`SexeTest`, écrit par Jean-Luc le 01/12/2026 ; ce test passe)
- ✅ Étape 2 (terminée le 01/12/2026 : `clean verify` code 0, 26 tests, méthode renommée `sexeDepuisTexte` par Jean-Luc, import `Null` retiré ; choix de Jean-Luc : le test des femmes reste en version Stream, pour comparer avec les tests paramétrés ; `@ValueSource` vide, « Homme » en double et « 654 » réglés le 01/12/2026, commits `2d6c4fd` et `a554c0b` faits par Jean-Luc, `clean verify` code 0 ; reste facultatif : `public`). Détail : test qui reproduit le problème de `depuisTexte`, puis correction. Constaté le 01/12/2026 : `.\mvnw.cmd test` lance 30 tests, 1 erreur (l'ancien `depuisTexte` sur un texte inconnu) ; Jean-Luc a écrit `switchSexeDepuisTexte` et des tests paramétrés. 2.3 espaces autour du texte ✅ (réglé le 01/12/2026 : 37 tests, seule l'ancienne erreur reste). Reste : 2.4 supprimer l'ancienne méthode et ses tests, renommer, import `Null` inutile dans `Sexe.java`, casse des noms de tests ; « M » et « m » donnent `Sexe.H` (réglé le 01/12/2026, tests ajoutés par Jean-Luc) ; 2.5 tests verts. Constaté le 01/12/2026 : `.\mvnw.cmd clean verify` code 0, 36 tests (cas `null` ajouté par Jean-Luc) ; commits faits puis regroupés par Jean-Luc (`659fa38`, `e83c6ce`, `7a34f8e`, présents sur la référence locale `origin/module3`), `clean verify` code 0 sur `7a34f8e`, code en commentaire supprimé. Reste (2.4) : test en double, « 654 », « Homme » en double, import `Null`, renommage en `depuisTexte`, noms et `public` des tests, import inutiles, accords des commentaires
- ▶️ Étape 3 : faux CSV format A dans `src/test/resources/fixtures/`, lecture des lignes (`Path`, `Files`, `try-with-resources`). 3.1 fixture `format_a_valide.csv` ✅ (contrôlée le 01/12/2026 : BOM, LF, UTF-8, 11 champs, données inventées ; quatre autres fixtures reprises à l'identique de ClubMailer C# ; prénom accentué réglé le 01/12/2026 ; reste : numéros `06` factices à remplacer par `00`, `format_a_sans_licence.csv` en LF), 3.1 bis `.gitattributes` ✅ (01/12/2026 : `attr/-text` sur les 5 fixtures ; `core.autocrlf=true` sur le poste ; commit à faire), 3.2 `LectureFichierTest` (en cours), test qui la lit, 3.3 vérification
- ⬜ Étape 4 : Apache Commons CSV, `ResultatLecture`, `LecteurParticipants` pour le format A
- ⬜ Étape 5 : noms de colonnes acceptés, colonnes obligatoires, lignes vides et en-têtes répétés
- ⬜ Étape 6 : détection du séparateur, format inconnu refusé
- ⬜ Étape 7 : détection de l'encodage (UTF-8 strict, puis Windows-1252), format B
- ⬜ Étape 8 : `@Email` et le domaine sans point, test puis décision
- ⬜ Étape 9 : fin de module (`verify`, vérification RGPD, question, commits)
- À décider à l'étape 4 : `Participant` n'a pas de date de naissance (ClubMailer C# en lit une).

**Module 2 — Modéliser un participant** (ouvert et terminé le 30/11/2026, mode « guide »)

- **Objectif final** : un `record Participant` complété, dont les règles (champs obligatoires, forme de l'email) sont déclarées avec Bean Validation et vérifiées dans JShell, avec `.\mvnw.cmd verify` vert.
- ✅ Étape 1 : dépendance `spring-boot-starter-validation` dans `pom.xml` (écrite par Jean-Luc ; `compile` code 0 et Hibernate Validator 9.1.6.Final vérifiés le 30/11/2026)
- ✅ Étape 2 : énumération du sexe et renommage des résultats d'email (renommage commité par Jean-Luc `02641b2` sur la branche `module2` ; `participant/ResultatSexe.java`, valeurs `H`, `F`, `I`, avec `libelle()`, écrite par Jean-Luc, `clean compile` code 0 le 30/11/2026 ; conseillé : nom `Sexe`, valeur `NON_RENSEIGNE`, « Femme » avec majuscule : réglé le 30/11/2026, fichier `participant/Sexe.java`)
- ✅ Étape 3 : `participant/Participant` complété par Jean-Luc (`nom`, `prenom`, `epreuve`, `email`, `licence`, `date`, `bonnet`, `mobile`, `sexe`, `club`, méthode `bigouden()`), contraintes posées ; relu, `clean verify` code 0 le 30/11/2026 ; reste (constaté à la reprise du 30/11/2026) : `date` et `bonnet` en commentaire, à rétablir ou à reporter au Module 3 : réglé le 30/11/2026, les deux composants sont rétablis
- ✅ Étape 4 : `Validator` essayé dans JShell par Jean-Luc le 30/11/2026 (champs et email invalides signalés ; email `""` accepté, email fait d'espaces refusé) ; `Sexe.depuisTexte` ajoutée, corrigée avec `isBlank()`, `clean verify` code 0 ; à revoir : `""` passe `@Email`
- ✅ Étape 5 (terminée le 30/11/2026) : `participant/VerificationEmail` (renvoie un `FormatEmail`, `Validator` reçu par le constructeur) : commencée par Jean-Luc ; import du `Validator` corrigé, `clean compile` code 0 le 30/11/2026 (remplace l'échec noté dans « Dernier état »). Mode « guide » : 5.1 ✅ `Validator` reçu par le constructeur (écrit par Jean-Luc, `clean compile` code 0 le 30/11/2026 ; import `Validation` inutile : retiré le 30/11/2026), 5.2 ✅ cas `VIDE` avec `emailRenseigne().isEmpty()` (écrit par Jean-Luc, `clean compile` code 0 le 30/11/2026), 5.3 ✅ forme de l'email avec `validateProperty(pParticipant, "email")` (écrit par Jean-Luc, `clean verify` code 0 le 30/11/2026 ; import `Email` inutile et paramètre `Validator` de la méthode privée : réglés le 30/11/2026 ; facultatif : commentaire plus court), 5.4 ✅ essai dans JShell par Jean-Luc (résultats conformes ; cas `null` non essayé par Jean-Luc, vérifié par Claude ; nom vide à reprendre à la question de fin de module)
- ✅ Étape 6 (terminée le 30/11/2026, `clean verify` code 0 sur `3cf47cb`) : `verify` ✅ (code 0 le 30/11/2026), question de fin de module (30/11/2026 : question 1 juste ; à revoir : l'objet est créé même avec un email invalide, un seul `Validator` partagé par tous les participants ; nouvelle question réussie le 30/11/2026), décision sur `date` et `bonnet` et sur `Sexe` (réglées), commits faits par Jean-Luc
- Règle métier : un email invalide ne rejette pas le participant, il est classé (`FormatEmail`).

**Module 1 — Java moderne (17 → 25)** (ouvert et terminé le 29/11/2026, mode « guide »)

- **Objectif final** : écrire et expliquer les nouveautés de Java sur de petits types du domaine, avec `.\mvnw.cmd verify` vert.
- ✅ Étape 1 : `var` et `List.of` dans JShell (aucun fichier, validée le 29/11/2026 sur les réponses de Jean-Luc)
- ✅ Étape 2 : `record Participant` (écrit par Jean-Luc, relu et compilé le 29/11/2026 ; `;` superflu retiré ensuite)
- ✅ Étape 3 : *text block* (`envoi/ModeleConfirmation.java` écrit par Jean-Luc, compilé le 29/11/2026 ; `final` sur la classe et virgule après l’email : réglés le 29/11/2026 (constaté à la reprise du 30/11/2026) ; à revoir : position du `"""` final)
- ✅ Étape 4 : énumération `FormatEmail` et `switch` en expression (écrite par Jean-Luc, relue et compilée le 29/11/2026 ; conseillé : renommer `INVALIDE` en `FORMAT_INVALIDE` ; essai du cas manquant non rapporté)
- ✅ Étape 5 : `Optional` (`Participant.emailRenseigne()`, utilisé par `ModeleConfirmation.corps` ; relue, `clean verify` code 0 le 29/11/2026 ; comportement avec un email blanc vérifié par Claude dans JShell)
- ✅ Étape 6 : interface `sealed` et *pattern matching* (6.1 `envoi/ResultatEnvoi.java` ✅ écrit par Jean-Luc, compilé le 29/11/2026 ; conseillé : composants `destinataire`, `motif`, `erreur`, sans `public` ni `;` superflus — 6.2 `switch` avec motifs ✅ méthode nommée `resultat`, compilée le 29/11/2026, `Ignore` et `Echec` portent aussi le destinataire (ajout de Jean-Luc) ; `resume`, noms des composants et import `Participant` inutile : réglés le 29/11/2026 (constaté à la reprise du 30/11/2026) — 6.3 vérification : Jean-Luc a écrit « suite », résultats non rapportés ; `clean verify` code 0 le 29/11/2026) ✅
- ✅ Étape 7 : 7.1 `toList()` dans JShell (résultat non rapporté, à reprendre à la question de fin de module), 7.2 aperçu des *virtual threads* ✅ (29/11/2026, affichages donnés par Jean-Luc), 7.3 retouches et vérification ✅ (`clean verify` code 0 le 29/11/2026 ; variables des motifs gardées avec le préfixe `p`), 7.4 question de fin de module ✅ (29/11/2026 ; à revoir : `map` transforme chaque élément, `toList()` crée la liste ; casse des noms de méthodes), 7.5 commit ✅

**Module 0 — Installation et premier projet Spring Boot** (terminé le 29/11/2026)

- **Objectif final** : un projet Spring Boot qui compile et démarre, avec un premier commit sans donnée sensible.
- ✅ Étape 1 (guide) — vérifier le JDK et IntelliJ IDEA (JDK 25.0.2 Oracle constaté, remplacé par Temurin 25.0.5.1 à l'étape 2.1 ; IntelliJ IDEA build IU-263.7307.353, édition Ultimate)
- ✅ Étape 2 (guide, terminée le 28/11/2026, `.\mvnw.cmd -q compile` code 0) — créer le projet à la main : 2.1 installer Temurin 25 et régler `JAVA_HOME` (✅ 25.0.5.1 vérifié sur le disque, `JAVA_HOME` et `Path` réglés par l'installateur) ; 2.2 projet Maven vide dans IntelliJ (✅ fichiers relus le 28/11/2026, compilation pas encore vérifiée ; dossier renommé `clubmailer-java`) ; 2.3 `artifactId` (✅ corrigé), puis Spring Boot : 2.3a parent 4.2.0 et `java.version` dans le `pom.xml` (relu sur le disque le 28/11/2026, compilation pas encore vérifiée), 2.3b dépendances `spring-boot-starter` et `spring-boot-starter-test` (relues sur le disque le 28/11/2026 ; JUnit Jupiter 6.1.3 vu dans IntelliJ, version gérée par Spring Boot : on la suit, même si la feuille de route dit « JUnit 5 »), 2.3c plugin Spring Boot (relu sur le disque le 28/11/2026 ; différence dépendance / plugin reprise avec Jean-Luc), 2.3d classe de démarrage `ClubMailerApplication` (écrite par Jean-Luc, relue le 28/11/2026, `.class` présent dans `target/`, `Main.java` supprimé, application pas encore lancée ; balayage des composants reformulé correctement par Jean-Luc), 2.3e `application.yml` (écrit par Jean-Luc, relu le 28/11/2026, copié dans `target/classes/`), 2.5 `.gitignore` (✅ règles RGPD écrites par Jean-Luc et relues ; test `git check-ignore` à faire à l'étape 5). 2.4 Maven Wrapper (✅ 28/11/2026 : `mvnw`, `mvnw.cmd`, `.mvn/wrapper/maven-wrapper.properties`, type `only-script`, `.\mvnw.cmd -v` affiche Maven 3.9.16 et Temurin 25.0.5.1 ; Maven 3.9.16 fourni avec IntelliJ : `C:\Program Files\JetBrains\IntelliJ IDEA 2025.3.2\plugins\maven-plugin\lib\maven3\bin\mvn.cmd`, vérifié ; le nom du dossier dit 2025.3.2 mais `build.txt` dit IU-263.7307.353) ; 2.5 placer `CLAUDE.md`, `AVANCEMENT.md` (✅ présents à la racine), compléter le `.gitignore` (règles RGPD)
- ✅ (3.1 arborescence, 3.2 `pom.xml`, 3.3 classe de démarrage, expliqués par Jean-Luc le 28/11/2026) — Étape 3 (guide) — lire la structure du projet, le `pom.xml` et la classe de démarrage
- ✅ (4.1 compiler ✅ `clean compile` lancé par Jean-Luc, phases expliquées le 28/11/2026, 4.2 tester et emballer ✅ `clean verify` lancé par Jean-Luc, jar de 9 221 922 octets et `.jar.original` de 2 679 octets vérifiés le 28/11/2026, aucun test, 4.3 lancer ✅ `spring-boot:run` le 28/11/2026 : démarrage en moins d'une seconde, arrêt seul, code 0) — Étape 4 (guide) — compiler, tester, lancer avec le Maven Wrapper
- ✅ (5.3 premier commit `30307cf`, vérifié le 28/11/2026 ; question de fin de module réussie le 29/11/2026 ; détail : 5.1 ✅ dépôt sur `main`, adresse de travail réglée en local et vérifiée, aucun commit ; `.gitignore` ignore désormais tout `.idea/` ; 5.2 vérification RGPD ✅ : 9 fichiers à publier, aucune adresse réelle ni numéro de téléphone, règles testées avec `git check-ignore -v` ; décision de Jean-Luc : remplacer lui-même, avant le commit, le nom du compte Windows par « Jean-Luc » dans les chemins de `CLAUDE.md` et `AVANCEMENT.md` ; 5.3 premier commit ✅) — Étape 5 (guide) — Git : adresse de travail, vérification RGPD, premier commit

## Fichiers clés du module en cours

- `pom.xml` : description du projet pour Maven (identité, version de Java).
- `src/main/java/fr/jardon/clubmailer/participant/Participant.java` : `record` d'un participant, ses contraintes Bean Validation et les méthodes `nomComplet()`, `emailRenseigne()`, `bigouden()`.
- `src/main/java/fr/jardon/clubmailer/participant/Sexe.java` : énumération du sexe, avec `libelle()` et `depuisTexte(...)`.
- `src/main/java/fr/jardon/clubmailer/participant/VerificationEmail.java` : classe l'email d'un participant dans un `FormatEmail`.
- `src/main/java/fr/jardon/clubmailer/participant/FormatEmail.java` : énumération du format d'un email (invalide, valide, vide), avec `libelle()`.
- `src/main/java/fr/jardon/clubmailer/envoi/ModeleConfirmation.java` : texte du mail de confirmation (*text block*).
- `src/main/java/fr/jardon/clubmailer/ClubMailerApplication.java` : classe de démarrage Spring Boot, paquetage `fr.jardon.clubmailer`.
- `.idea/misc.xml` : réglages IntelliJ du projet (JDK `temurin-25`, niveau de langage 25).
- `AVANCEMENT.md` et `CLAUDE.md` : mémoire du projet et repères pour Claude Code.
- `src/main/java/fr/jardon/clubmailer/envoi/ResultatEnvoi.java` : les trois issues d'un envoi (interface `sealed`) et méthode `resume`.
- `.gitignore` : liste de ce que Git ne doit pas suivre (règles RGPD présentes).

## Part du code écrite par Claude (suivi ouvert le 27/11/2026)

- **Méthode** : lignes non vides, hors commentaires, des fichiers `.java` de `src/` (et `.ts` de `frontend/src/` à partir du Module 13), sans `target/` ni `node_modules/`. Une ligne compte « Claude » si Claude l'a écrite ou réécrite (modification directe, ou code complet en mode « corrige » recopié). Les lignes écrites par Jean-Luc à partir d'un squelette à trous ou d'un indice comptent « Jean-Luc ».
- **Mesure** (28/11/2026) : seul fichier `.java` : `Main.java`, généré par IntelliJ (ni « Claude » ni « Jean-Luc ») ; lignes écrites par Claude : 0.
- **Mesure** (28/11/2026, après renommage du dossier) : `Main.java` seul, 9 lignes non vides hors commentaires, générées par IntelliJ ; lignes écrites par Claude : 0.
- **Mesure** (28/11/2026, reprise après correction de l'`artifactId`) : `Main.java` seul, 9 lignes non vides hors commentaires, générées par IntelliJ ; lignes écrites par Claude : 0.
- **Mesure** (28/11/2026, après 2.3d) : seul fichier `.java` : `ClubMailerApplication.java`, 9 lignes non vides hors commentaires, écrites par Jean-Luc (squelette à trous) ; `Main.java` supprimé ; lignes écrites par Claude : 0.
- **Mesure** (28/11/2026, après le premier commit) : `ClubMailerApplication.java` seul, 9 lignes non vides hors commentaires, écrites par Jean-Luc ; lignes écrites par Claude : 0.
- **Mesure** (29/11/2026, reprise pendant le Module 1) : 32 lignes (`ClubMailerApplication.java` 9, `ModeleConfirmation.java` 14, `Participant.java` 6, `FormatEmail.java` 3, ce dernier encore vide : auteur non constaté) ; lignes écrites par Claude : 0.
- **29/11/2026, étape 4** : `FormatEmail.java` complété par Jean-Luc à partir d'un squelette à trous ; lignes écrites par Claude : 0.
- **Mesure** (29/11/2026, avant le dernier commit du Module 1) : 62 lignes (`ClubMailerApplication.java` 9, `ModeleConfirmation.java` 17, `Participant.java` 10, `FormatEmail.java` 13, `ResultatEnvoi.java` 13) ; écrites par Claude et présentes : 18 (environ 29 %).
- **Journal des lignes écrites par Claude** :

| Date | Fichier → élément | Lignes | Mode | Encore présentes ? |
|------|-------------------|--------|------|--------------------|
| 29/11/2026 | `FormatEmail.java` → énumération entière (rétablie après écrasement, recopiée du code donné) | 13 | corrige | oui |
| 29/11/2026 | `Participant.java` → filtre de `emailRenseigne()` | 1 | corrige | oui (appliquée après un essai de Jean-Luc, relue à la fin de l'étape 5) |
| 29/11/2026 | `ModeleConfirmation.java` → déclaration de classe, ligne de l'email, appel `formatted` | 4 | corrige | oui |

- **Mesure** (29/11/2026, étape 5) : 49 lignes (`ClubMailerApplication.java` 9, `ModeleConfirmation.java` 17, `Participant.java` 10, `FormatEmail.java` 13) ; écrites par Claude et présentes : 17 (environ 35 %).
- **Mesure** (29/11/2026, fin de l'étape 5) : 49 lignes ; écrites par Claude et présentes : 18 (environ 37 %).
- **Mesure** (30/11/2026, reprise pendant l'étape 5 du Module 2) : 122 lignes (`ClubMailerApplication.java` 9, `ModeleConfirmation.java` 17, `ResultatEnvoi.java` 13, `Participant.java` 26, `FormatEmail.java` 13, `Sexe.java` 20, `VerificationEmail.java` 24) ; écrites par Claude et présentes : 13 (environ 11 %) ; 5 lignes de `FormatEmail.java` réécrites par Jean-Luc (`02641b2`).
- **Mesure** (30/11/2026, fin de l'étape 5 du Module 2) : 118 lignes (`VerificationEmail.java` 20, autres fichiers inchangés) ; écrites par Claude et présentes : 13 (environ 11 %).
- **Mesure** (30/11/2026, fin du Module 2) : 120 lignes (`ClubMailerApplication.java` 9, `ModeleConfirmation.java` 17, `ResultatEnvoi.java` 13, `FormatEmail.java` 13, `Participant.java` 28, `Sexe.java` 20, `VerificationEmail.java` 20) ; écrites par Claude et présentes : 11 (environ 9 %), après réécriture par Jean-Luc d'une ligne de `FormatEmail.java` et d'une ligne de `ModeleConfirmation.java`.

## Historique des modules

- [x] Module 0 — Installation et premier projet Spring Boot (29/11/2026)
- [x] Module 1 — Java moderne (17 → 25) pour quelqu'un qui connaît Java 8 (29/11/2026)
- [x] Module 2 — Modéliser un participant (record, Bean Validation) (30/11/2026)
- [ ] Module 3 — Lire le vrai export CSV, avec les tests dès le départ
- [ ] Module 4 — Collections et Streams
- [ ] Module 5 — Exceptions et journalisation
- [ ] Module 6 — Intégration continue GitHub Actions ET GitLab CI
- [ ] Module 7 — Les fondations de Spring (IoC, injection, configuration, profils)
- [ ] Module 8 — API REST avec Spring Web
- [ ] Module 9 — Base de données : Spring Data JPA, PostgreSQL, Flyway, Testcontainers
- [ ] Module 10 — Import du CSV en base : service transactionnel, puis Spring Batch
- [ ] Module 11 — Envoi des mails (Spring Mail, Mailpit, drapeau `clubmailer.envoi.mode`)
- [ ] Module 12 — Sécurité avec Spring Security (JWT, rôles, BCrypt, CORS)
- [ ] Module 13 — Front-end Angular
- [ ] Module 14 — Docker et Docker Compose de bout en bout
- [ ] Module 15 — Qualité (JaCoCo, Mockito, Spotless, PIT)
- [ ] Module 16 — Livraison (CD) et observabilité (Actuator)
- [ ] Module 17 (optionnel) — IA dans l'application (Spring AI)

## Décisions techniques prises (à ne pas redécider)

- **27/11/2026 — Pourquoi ce projet** : clone Java / Spring Boot de ClubMailer, pour couvrir les critères des offres Java de la zone (Spring Boot, Spring Data, Spring Security, Spring Batch, Angular, GitLab CI, Docker, JUnit, PostgreSQL). Revu : jamais (raison d'être du projet).
- **27/11/2026 — Forme de l'application** : API REST Spring Boot + base PostgreSQL + front Angular, et non une application console comme ClubMailer C#. Pourquoi : c'est la forme demandée par les offres « full stack Java / Angular ». Revu au : Module 8.
- **27/11/2026 — Tests dès le Module 3** (et non après la CI comme en C#) : Jean-Luc connaît déjà la démarche (xUnit sur ClubMailer C#). Revu au : Module 15.
- **27/11/2026 — Tests d'intégration de la base avec Testcontainers (vrai PostgreSQL), pas H2.** Pourquoi : H2 ne se comporte pas comme PostgreSQL. Revu au : Module 9.
- **27/11/2026 — Sécurité des envois** : drapeau `clubmailer.envoi.mode` (`SIMULATION` par défaut / `TEST` vers Mailpit ou Ethereal / `REEL` avec confirmation), sur le modèle de `Envoi:Mode` de ClubMailer C#. Revu au : Module 11.
- **27/11/2026 — CI/CD en double** (GitHub Actions ET GitLab CI), sur les dépôts publics du compte de travail, comme ClubMailer C#. Revu au : Module 6.

- **28/11/2026 — JDK : Eclipse Temurin 25** (choix de Jean-Luc, remplace le JDK Oracle ; même distribution que la future CI). Revu au : Module 6.
- **28/11/2026 — Projet créé à la main, sans start.spring.io** (choix de Jean-Luc) : projet Maven vide par l'assistant d'IntelliJ, puis parties Spring Boot écrites à la main. Cibles : Java 25, Spring Boot 4.2.0 (version stable par défaut ce jour), jar, YAML, dépendances ajoutées module par module. Revu au : Module 7.

- **29/11/2026 — Module 1** : essais jetables dans JShell ; types gardés dans le paquetage `fr.jardon.clubmailer.participant` (paquetages par fonctionnalité), complétés au Module 2. Revu au : Module 2.

## Ménage et tâches en attente

- **28/11/2026 — Chemins anonymisés** : dans `AVANCEMENT.md` et `CLAUDE.md`, le nom du compte Windows est remplacé par `%USERPROFILE%` (il reliait l'identité de travail à l'ancien compte). Règle : ne jamais écrire le nom du compte Windows dans un fichier suivi par Git. Vérifié avant le premier commit : aucun nom de compte, email ou numéro de téléphone dans les fichiers non suivis ; `.idea/` et `target/` ignorés (`git check-ignore -v`).
- Dossier du projet confirmé le 28/11/2026 : `%USERPROFILE%\IdeaProjects\clubmailer-java`.
- Confirmer les noms des dépôts publics (Module 6).
- Régler `git config user.email` sur l'adresse de travail dans le dépôt du projet (sans `--global`) avant le premier commit. ✅ Vérifié le 28/11/2026.
- **29/11/2026 — Nom d'auteur Git** : `git config --local user.name` réglé sur le nom de travail (décision de Jean-Luc ; remplace un pseudo). Le premier commit `30307cf` porte encore l'ancien nom d'auteur : à corriger avant le premier push si Jean-Luc le veut (`git commit --amend --reset-author --no-edit`). `CLAUDE.md` dit maintenant où lire l'identité de travail sans la recopier.
- **29/11/2026 — Nom d'auteur du premier commit** ✅ réglé : l'historique local ne contient plus `30307cf` ; `e175c10` et `0d0f06d` portent le nom et l'adresse de travail. La ligne précédente sur `30307cf` est close.
- **29/11/2026 — Premier envoi constaté** : `origin/main` et `cicd/main` sur `3d42e98` (références locales). `cicd` utilise les alias SSH et les comptes de travail ; le nom du dépôt GitLab déclaré est `clubmail_java`, différent de la convention (à confirmer par Jean-Luc). Vérification de l'historique : aucun nom d'ancien compte, adresse hors `@example.com` ni téléphone. Visibilité des dépôts non vérifiée. La ligne ci-dessous (« Rien n'a encore été poussé ») est dépassée.
- **29/11/2026 — Remotes vérifiés** : `origin` = le dépôt privé (même modèle que ClubMailer C#), `cicd` = les deux dépôts publics de travail. Rien n'a encore été poussé (aucune référence distante).
- **Avant tout `git push`** (Jean-Luc s'en occupe) : vérifier avec `git remote -v` que les adresses de `cicd` utilisent les alias SSH de travail et désignent les bons comptes et dépôts (convention : section « Repères techniques » du skill). Vérifier que le dépôt de `origin` est privé.
- Ne pas copier `SKILL-tuteur-java-clubmailer.md` (profil et adresses personnelles) dans le dossier du projet : seulement `CLAUDE.md`, `AVANCEMENT.md` et `.gitignore`. ✅ Fait le 28/11/2026 : déplacé dans `%USERPROFILE%\IdeaProjects\ClubMailer-Java-kit\`.
- Étape 5 : vérifier les règles du `.gitignore` avec `git check-ignore -v` (`.idea/workspace.xml` est déjà ignoré par `.idea/.gitignore`).
