# Appli Muscu

Application de l'athlète hybride : musculation intelligente + course à pied.
Prototype web (`www/index.html`) emballé en appli Android avec [Capacitor](https://capacitorjs.com).

## Installer l'appli sur le téléphone

1. Sur le téléphone, ouvrir la page **Releases** du dépôt :
   https://github.com/raphiki28/Appli_Muscu/releases/latest
2. Télécharger le fichier `AppliMuscu-v1.0.X.apk`.
3. Ouvrir le fichier téléchargé. Android demande d'autoriser l'installation
   depuis le navigateur : accepter, puis « Installer ».
4. Au premier lancement d'une séance, autoriser les notifications : c'est ce
   qui fait sonner la fin du repos écran verrouillé.

Les nouvelles versions s'installent par-dessus l'ancienne sans effacer les
données (signature fixe, fichier `android/app/appli-muscu.keystore`).

## Comment une version est construite

À chaque modification envoyée sur la branche `main`, GitHub Actions
(`.github/workflows/android.yml`) construit l'APK et le publie dans Releases.

## Structure

- `www/index.html` : toute l'appli (HTML/CSS/JS, un seul fichier).
- `android/` : projet Android généré par Capacitor.
- `capacitor.config.json` : nom et identifiant de l'appli.

## Données

Stockées sur le téléphone (stockage local de l'appli). Seule sauvegarde :
Profil > Sauvegarde > « Copier l'export ». Pour reprendre les données du
prototype web : « Copier l'export » dans le prototype, puis coller dans
Profil > « Importer un export » de l'appli.
