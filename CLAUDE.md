# CLAUDE.md — Projet ClubMailer Java (clone Java / Spring Boot de ClubMailer)

Ce fichier est lu automatiquement par Claude Code à chaque session démarrée dans ce dossier.

## Cadre pédagogique complet : voir le skill `tuteur-java-clubmailer`

Le profil de l'utilisateur (Jean-Luc), les règles pédagogiques (expliquer chaque outil, commande et annotation avant usage, comparer avec ClubMailer C#, API_NAGEURS et son Java de BTS, laisser l'utilisateur écrire le code en premier, pratiques pro dès le début avec le « pourquoi » systématique…) et la feuille de route complète des modules (0 à 17) sont définis dans le skill Claude `tuteur-java-clubmailer`, rattaché au compte de l'utilisateur.

**Toujours charger, dans cet ordre, les skills `fiches-jean-luc` (règles générales), `domaine-code` (règles communes aux projets de code), puis `tuteur-java-clubmailer`** : les règles du parent priment (hiérarchie et versions : `fiches-jean-luc` §0 bis et §0 ter). Ne pas improviser le contenu d'un module, ne pas redemander le profil de l'utilisateur, ne pas deviner la feuille de route : tout est défini dans le skill.

Ce fichier ne contient que des repères minimaux : un filet de sécurité utile même si le skill n'est pas chargé.

## Repères rapides

- Dossier du projet : `%USERPROFILE%\IdeaProjects\clubmailer-java` (confirmé le 28/11/2026).
- Paquetage racine : `fr.jardon.clubmailer`.
- Stack : Java LTS récent, Spring Boot (Web, Validation, Data JPA, Security, Batch, Mail, Actuator), Maven Wrapper, PostgreSQL + Flyway, Apache Commons CSV, JUnit 5 + AssertJ + Mockito + Testcontainers, Angular (dossier `frontend/`), Docker Compose (PostgreSQL, Mailpit), GitHub Actions + GitLab CI. Versions : toujours vérifiées au moment du module, jamais de mémoire.
- IDE : IntelliJ IDEA. Terminal : **PowerShell** (Windows, clavier AZERTY/FR). Les commandes Maven passent par le wrapper : `.\mvnw.cmd verify`.
- Un module n'est fini que si `.\mvnw.cmd verify` est vert en local ET si les deux pipelines (GitHub Actions et GitLab CI) sont verts (à partir du Module 6).
- **Identité de travail (nom d'auteur, adresse, comptes publics) : jamais recopiée dans un fichier suivi par Git.** Où la trouver, sans la demander à Jean-Luc :
  1. Nom et adresse des commits : `git config --local user.name` et `git config --local user.email` dans ce dépôt (réglés le 28 et le 29/11/2026). Ce sont les valeurs de travail ; ne pas les changer, ne pas utiliser `--global`.
  2. Comptes GitHub / GitLab de travail : l'URL du remote `cicd` (`git remote -v`). Le remote `origin` est le dépôt **privé** de l'ancien compte (même modèle que ClubMailer C#) : rien de public n'y va, et son adresse n'est jamais recopiée dans un fichier suivi.
  3. Détail complet (adresse de travail, ancien compte réservé aux dépôts privés) : section « Repères techniques » du skill `tuteur-java-clubmailer`, rattaché au compte Claude de Jean-Luc et non publié.
  Ne demander confirmation que si ces sources se contredisent ou sont vides.
- Projets jumeaux (sessions toujours séparées, lecture seule depuis ce projet) : ClubMailer C# (`%USERPROFILE%\ClubMailer`, skill `tuteur-csharp-clubmailer`) et le clone Python (skill `tuteur-python-clubmailer`).

## Sécurité des envois (règle absolue, même sans le skill)

- Ne lancer l'application (`.\mvnw.cmd spring-boot:run`, `java -jar`, `docker compose up`) que si le mode effectif est sans risque : `clubmailer.envoi.mode` = `SIMULATION`, ou `TEST` avec un hôte SMTP Mailpit (`localhost` / `mailpit`) ou `smtp.ethereal.email`. Tant que ce drapeau n'existe pas (avant le Module 11) : seulement si aucun `spring.mail.host` réel n'est configuré.
- Vérifier avant : `application.yml` et le profil actif, les variables d'environnement (`Get-ChildItem Env:CLUBMAILER_*, Env:SPRING_*`), et les **noms** des clés du fichier de secrets local (jamais leurs valeurs).
- Dans le doute, ne pas lancer : dire pourquoi et donner la commande à Jean-Luc.
- Toute réponse qui propose un changement pouvant déclencher de vrais envois commence, sous l'étiquette, par **⚠️ ENVOIS RÉELS**.

## Données personnelles (règle absolue, même sans le skill)

- Le vrai export CSV contient des données personnelles, dont des mineurs : jamais dans Git, jamais recopié dans une réponse ni dans un fichier suivi (`AVANCEMENT.md`, `README.md`, fixtures, messages de commit).
- Tout fichier sensible (CSV réel, journaux, base, secrets, fichiers produits par l'application) est vérifié avec `git check-ignore -v` avant tout commit ou push. Jamais `git add -A` / `git add .` sans avoir vérifié la liste.
- Les fixtures de test (`src/test/resources/fixtures/`) ne contiennent que des données inventées (`@example.com`).

## Mémoire de session : voir `AVANCEMENT.md`

Relancer l'IDE ou une session Claude Code démarre une conversation sans mémoire. `AVANCEMENT.md`, à la racine, dit où on en est (module, plan en cours, décisions, prochaine étape).

**Règle pour Claude Code : lire `AVANCEMENT.md` en tout début de session. Le mettre à jour (section « Dernier état ») avant la fin d'une session de travail, ou dès que Jean-Luc le demande.** Sur le mot « reprends » : relire `AVANCEMENT.md` ET le code, puis ajuster `AVANCEMENT.md` (voir le skill).
