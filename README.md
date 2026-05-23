# Academy Manager - Rapport de Projet Mobile

Ce projet consiste en une application Android permettant de gérer l'inscription d'étudiants via un Web Service PHP 8. L'application utilise la bibliothèque **Volley** pour la communication réseau et **Gson** pour le traitement des données JSON.

## Structure du Projet

### 1. Backend (PHP 8 & MySQL)
Le backend est structuré de manière modulaire :
- **Base de données** : `academy_db` avec une table `student_records`.
- **Modèle** : Classe `Student` représentant les données.
- **Operations** : Gestionnaire CRUD pour les interactions avec la base de données.
- **API** : Points d'entrée (endpoints) pour la création (`add_entry.php`) et la récupération (`fetch_all.php`) des données au format JSON.

### 2. Application Android
L'application mobile est composée des éléments suivants :
- **EnrollmentActivity** : Interface utilisateur pour la saisie des informations (Nom, Prénom, Ville, Genre).
- **Modèle de données** : Classe Java `Student` mappée sur les données du serveur.
- **Gestion Réseau** : Utilisation de `RequestQueue` de Volley pour envoyer des requêtes POST de manière asynchrone.
- **Sécurité** : Configuration `network_security_config` pour autoriser le trafic HTTP en local (10.0.2.2).

## Technologies Utilisées
- **Langage** : Java (Android), PHP 8.
- **Bibliothèques Android** : 
    - `com.android.volley:volley:1.2.1`
    - `com.google.code.gson:gson:2.10.1`
- **Serveur** : XAMPP (Apache + MySQL).

## Installation
1. Configurer la base de données MySQL à l'aide des scripts fournis dans le dossier backend.
2. Déployer les scripts PHP sur un serveur Apache (ex: `htdocs/projet/`).
3. Compiler et lancer l'application Android sur un émulateur.

---
*Réalisé dans le cadre du Lab de Développement Mobile.*
