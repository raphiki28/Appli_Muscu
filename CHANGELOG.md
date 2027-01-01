# Notes de version — Appli Muscu

Les versions sont publiées ensemble, après test, sur décision de Raphaël.
Chaque section ci-dessous devient la note de version affichée sur GitHub.

## En préparation (prochaine version)

Prévue en v1.1.0. Testé sur écran de téléphone simulé ; pas encore testé sur le vrai téléphone.

- **Séries d'échauffement** : réglage par exercice (0 à 3 séries, champ « Échauffement »).
  Charges proposées automatiquement à partir de la charge de travail (1 série : 60 % × 8 ;
  2 séries : 50 % × 8 puis 75 % × 4 ; 3 séries : 40 % × 8, 60 % × 5, 80 % × 3), récup 45 s,
  bouton « Échauffement fait » ou « Passer ». Ne compte ni dans les stats ni dans la progression.
  En duo, un seul échauffement pour vous deux, avec la charge de chacun.
- **Ajouter un exercice pendant la séance** : bouton « ➕ Ajouter un exercice ». Il passe juste
  après l'exercice en cours ; case à cocher pour l'ajouter aussi au programme. En duo, le
  partenaire a ses propres charges (ou le calibrage si c'est sa première fois).
- **Export vers l'agenda du téléphone** (Programmes > Semaine) : choix de l'agenda (ton agenda
  Google), chaque séance devient un événement répété chaque semaine avec le détail.
  Ré-exporter remplace les événements créés la fois précédente.
- **Nettoyage** : onglets Nutrition, Activité, Sommeil et Corps retirés de l'Historique, ainsi que
  les objectifs et la taille dans le Profil. Tes anciennes données restent stockées. L'import
  de fichier ne lit plus que les exports d'activités Garmin.

## v1.0.4 — 1er janvier 2027

- Fin de repos : vibration forte (3 vibrations longues) et son de notification.

## v1.0.3 — 29 décembre 2026

- Fin de repos : autorisation des notifications demandée dès l'ouverture de l'appli.
- Profil > Fin du repos : bouton « Tester la fin de repos (10 s) » avec diagnostic.

## v1.0.2 — 29 décembre 2026

- Première version Android : séances muscu et course, progression automatique,
  machine occupée, calibrage, historique, profils et séance en duo.
- Notification de fin de repos écran verrouillé, bouton retour Android.
