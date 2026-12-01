# TP 4 – Gestion des magasins SoftDev

Application Java console de gestion dynamique de magasins, de produits et d'employés. Les données restent en mémoire pendant la session. La démonstration pédagogique initiale est conservée comme mode distinct.

## Architecture

- `Miage1.gestionMagasin.produits` : `Produit`, `ProduitFruit`, `ProduitLegume`, `ICritere`, `ListeProduits`.
- `Miage1.gestionMagasin.magasins` : `Magasin`, `ListMag`, `GestionMagasin`.
- `Miage1.gestionMagasin.employes` : `Employe`, `Caissier`, `Vendeur`, `Responsable`.
- `Miage1.gestionMagasin.exceptions` : exceptions métier vérifiées.
- `Miage1.gestionMagasin.app` : `Main`, `ConsoleApplication` et `Demonstration`.

L'interface console est séparée des classes métier. Les produits et magasins reposent sur des `LinkedList`; les employés sont stockés dans une `ArrayList`. Les prix sont validés entre 0 et 1000, les dates doivent respecter fabrication < expiration, et les produits sont comparés par identifiant.

## Compilation et exécution

Depuis la racine du projet, avec un JDK 17 ou ultérieur :

```sh
mkdir -p out
javac -d out $(find src -name '*.java')
java -cp out Miage1.gestionMagasin.app.Main
```

Au démarrage, choisir :

1. Gestion interactive avec des données vides.
2. Démonstration pédagogique existante (magasins Bonprix et Monoprix et scénarios du TP).
3. Démonstration, puis menu interactif avec les magasins et données de cette démonstration.

Le menu interactif permet de créer un magasin, d'ajouter, rechercher, modifier et supprimer un produit, de créer et afficher des employés et leurs salaires, ainsi que de consulter les statistiques et les produits expirés. Chaque opération propre à un magasin demande son identifiant. Les erreurs de saisie sont redemandées ou présentées clairement ; une modification de produit est validée avant d'être appliquée.

## Scénarios vérifiés

Le mode démonstration couvre les données initiales prescrites, les limites de produits et d'employés, les doublons, les prix et dates invalides, les salaires polymorphes, la fraîcheur saisonnière, les produits expirés, les statistiques, le magasin vide, la recherche infructueuse et les suppressions dans une liste chaînée. Le mode interactif a également été exécuté avec des opérations de création de magasin et de produit, recherche, modification, ajout et affichage de salaire, statistiques et suppression.

L'expiration est déterminée par rapport à `LocalDate.now()`. Un magasin sans produit a un prix moyen de `0.0`; un magasin vide renvoie `null` pour le produit le plus cher.
