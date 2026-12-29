# Consignes pour Claude — Appli Muscu

- Raphaël n'est pas développeur : expliquer simplement, une décision à la fois.
- Direction produit : guide du 28/12/2026 (consigné dans le projet Notion « Appli muscu »).
  Cœur = muscu + course. Ne pas élargir le périmètre sans le signaler.
- Toujours distinguer : implémenté et testé / implémenté non testé / envisagé.
- Toute l'appli est dans `www/index.html`. Après modification : vérifier la syntaxe JS,
  tester sur un écran de téléphone (390 px), y compris reprise après fermeture et
  données stockées dans un ancien format.
- Ne jamais changer `appId` ni la keystore : sinon la mise à jour efface les données.
- Consigner versions et décisions dans Notion (projet « Appli muscu »).
