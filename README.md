# Bibliothèque Virtuelle

Application Full-Stack de gestion de livres. Ce projet est composé d'une API REST en Java (Spring Boot) pour le backend et d'une interface utilisateur en TypeScript (Angular) pour le frontend.

## Fonctionnalités

* **Lister les livres :** Affichage dynamique du catalogue complet de la bibliothèque (Titre, Auteur, Année, Genre).
* **Ajouter un livre :** Formulaire permettant d'insérer un nouveau livre dans la base de données.
* **Modifier un livre :** Bouton d'édition qui pré-remplit le formulaire pour mettre à jour les informations d'un livre existant.
* **Supprimer un livre :** Bouton de suppression avec une demande de confirmation pour éviter les erreurs.
* **Mise à jour dynamique :** Le tableau se rafraîchit automatiquement après chaque action (ajout, édition, suppression) sans avoir besoin de recharger la page.

## Lancer le projet

L'application nécessite de lancer simultanément deux terminaux : un pour le backend et un pour le frontend.

### 1. Lancer le Backend (Spring Boot)

Ouvrez un premier terminal, placez-vous dans le dossier racine du backend (celui qui contient le fichier `pom.xml`) et exécutez la commande suivante :

mvn spring-boot:run

### 2. Lancer le Frontend

Pour commencer exécutez cette commande

npm install

Dans le deuxième terminal, placez-vous dans le dossier racine du frontend et executer la commande suivante

ng serve -o
