# Sonelgaz Intervention - Application Android

Une application mobile Android native développée en Java pour la gestion, le suivi et le reporting des interventions techniques au sein de **Sonelgaz

# À propos du projet

**Sonelgaz Intervention** (`com.example.sonelgazintervention`) est conçue pour fluidifier la communication et le suivi opérationnel entre les **superviseurs** et les **techniciens** sur le terrain. L'application fonctionne avec une base de données locale intégrée permettant de gérer les comptes utilisateurs, d'assigner des tâches, de mettre à jour l'état des interventions et de soumettre des rapports détaillés.

---

## Fonctionnalités principales

###  Authentification et Gestion de Profil
* **Connexion sécurisée (`LoginActivity`)** : Authentification avec redirection intelligente selon le rôle de l'utilisateur (Superviseur ou Technicien).
* **Gestion du compte (`MonCompteActivity`)** : Consultation et mise à jour des informations personnelles de l'utilisateur.

### 👨 Espace Superviseur
* **Tableau de bord (`SuperviseurActivity`)** : Vue d'ensemble des opérations et accès rapide aux outils de gestion.
* **Saisie d'intervention (`SaisieActivity`)** : Création et enregistrement de nouvelles demandes d'intervention.
* **Affectation (`AffecterInterventionActivity`)** : Attribution des interventions enregistrées aux techniciens disponibles.

###  Espace Technicien
* **Tableau de bord (`TechnicienActivity`)** : Accès à l'espace de travail dédié au technicien.
* **Liste des interventions (`ListeInterventionsTechActivity`)** : Consultation des missions assignées.
* **Suivi d'état (`ChangerEtatActivity`)** : Mise à jour en temps réel du statut d'une intervention (ex: *En attente*, *En cours*, *Terminée*).
* **Reporting (`FormulaireRapportActivity` & `ConfirmationRapportActivity`)** : Rédaction, soumission et validation des rapports de fin d'intervention.

---

##  Architecture du projet

Le projet suit la structure standard d'une application Android native :

```text
app/
└── src/
    └── main/
        ├── java/com/example/sonelgazintervention/
        │   ├── MainActivity.java                   # Point d'entrée / Écran d'accueil
        │   ├── LoginActivity.java                  # Gestion de l'authentification
        │   ├── DatabaseHelper.java                 # Gestion de la base de données SQLite
        │   ├── MonCompteActivity.java              # Profil utilisateur
        │   ├── SuperviseurActivity.java            # Interface principale Superviseur
        │   ├── SaisieActivity.java                 # Création d'une intervention
        │   ├── AffecterInterventionActivity.java   # Assignation aux techniciens
        │   ├── TechnicienActivity.java             # Interface principale Technicien
        │   ├── ListeInterventionsTechActivity.java # Liste des tâches du technicien
        │   ├── ChangerEtatActivity.java            # Modification du statut d'intervention
        │   ├── FormulaireRapportActivity.java      # Saisie du rapport d'intervention
        │   └── ConfirmationRapportActivity.java    # Confirmation d'envoi du rapport
        └── res/
            ├── drawable/                           # Ressources graphiques (logo, icônes)
            └── layout/                             # Fichiers d'interface utilisateur XML
```

---

##  Technologies utilisées

* **Langage :** Java
* **SDK :** Android SDK
* **Base de données locale :** SQLite (via `SQLiteOpenHelper` dans `DatabaseHelper`)
* **Interface utilisateur :** XML Layouts, ViewBinding / DataBinding
* **Outil de build :** Gradle

---

##  Installation et configuration

1. **Cloner ou extraire le projet**
   Assurez-vous d'avoir le dossier complet du projet sur votre machine locale.

2. **Ouvrir dans Android Studio**
   * Lancez **Android Studio**.
   * Sélectionnez **File > Open** et naviguez jusqu'au répertoire racine du projet.
   * Laissez Gradle synchroniser et télécharger les dépendances nécessaires.

3. **Compiler et exécuter**
   * Connectez un appareil Android physique (avec le *Débogage USB* activé) ou lancez un émulateur Android (AVD).
   * Cliquez sur le bouton **Run** pour installer et démarrer l'application.

---

##  Utilisation

1. Lancez l'application sur votre appareil.
2. Connectez-vous via l'écran de connexion avec vos identifiants **Superviseur** ou **Technicien**.
3. **En tant que Superviseur :** Créez une nouvelle intervention puis affectez-la à un technicien depuis votre tableau de bord.
4. **En tant que Technicien :** Consultez votre liste d'interventions, mettez à jour l'avancement des travaux et remplissez le formulaire de rapport une fois la tâche accomplie.