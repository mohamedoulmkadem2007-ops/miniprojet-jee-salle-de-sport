# FightClubJEE

Application web JEE simple de gestion d'une salle de sport, réalisée avec Java 17, Jakarta Servlet/JSP, JDBC et MySQL 8.

## Dépôt GitHub

https://github.com/mohamedoulmkadem2007-ops/miniprojet-jee-salle-de-sport

## Fonctions

- Rôles ADMIN et COACH avec droits distincts.
- Tableau de bord : adhérents, abonnements actifs, séances à venir et réservations.
- CRUD des adhérents, abonnements et séances.
- Recherche textuelle et filtre par état d'abonnement.
- Réservation bloquée si l'abonnement est expiré, si la séance est passée ou complète, ou si la réservation existe déjà.
- Photo de membre facultative, API JSON des adhérents et exemple de page client avec fetch().
- Messages de succès, confirmation de suppression et export CSV réservé à ADMIN.

## Prérequis

- JDK 17
- Eclipse Enterprise Java / Web Tools
- Apache Tomcat 10.x
- MySQL 8.x (MariaDB de XAMPP convient pour le développement local)

## Base de données

1. Démarrer MySQL.
2. Exécuter `sql/schema.sql` avec un compte administrateur local.
3. Créer un utilisateur MySQL dédié à l'application et lui accorder les droits SELECT, INSERT, UPDATE et DELETE sur `fightclub_tp`.
4. Dans `src/main/webapp/META-INF/context.xml`, ajouter localement les paramètres username et password de cet utilisateur. Ne committer jamais ces valeurs.
5. Exécuter `sql/data.sql` pour charger dix adhérents, abonnements, séances et réservations.

Pour une base existante créée avec une ancienne version, exécuter une fois `sql/migration_abonnement_type.sql` afin d'autoriser les noms d'abonnement personnalisés.

Les fichiers ne contiennent pas de mot de passe de base de données. Ne publiez pas votre mot de passe local dans Git.

## Import et lancement dans Eclipse

1. Choisir `File > Import > Existing Projects into Workspace` et sélectionner le dossier du projet.
2. Vérifier le JDK 17 et ajouter un runtime Tomcat 10.
3. Configurer la ressource JNDI `jdbc/FightClub` dans `META-INF/context.xml`.
4. Démarrer ou redémarrer Tomcat avec `Run As > Run on Server`.
5. Ouvrir `http://localhost:8080/FightClubJEE/`.

Le redémarrage de Tomcat recharge la configuration JNDI et le pool JDBC.

## Comptes de démonstration

Créer deux comptes sur la page d'inscription. Les nouveaux comptes prennent le rôle COACH. Pour donner le rôle ADMIN à un compte de démonstration, utiliser un compte MySQL local et mettre à jour son rôle dans la table `utilisateur`. Choisir vos propres noms et mots de passe; aucun secret de compte n'est fourni dans le dépôt.

## Architecture

`Navigateur → FrontController → Command → Service → Repository/DAO → DataSource MySQL → JSP`

Les JSP de gestion sont dans `WEB-INF/vues`. Le contrôleur choisit une Command par action; les règles sont dans les services; les DAO utilisent des `PreparedStatement`. Le choix du Bridge de connexion est fait dans `Demarrage.java`.

## Fichiers de remise

- `sql/schema.sql` : structure de la base.
- `sql/data.sql` : jeu d'essai.
- `FightClubJEE.war` : archive à déployer sur Tomcat 10, après configuration de JNDI.
- `Rapport_FightClubJEE.pdf` : rapport du projet.

Le dépôt GitHub du groupe : https://github.com/mohamedoulmkadem2007-ops/miniprojet-jee-salle-de-sport


