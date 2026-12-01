package Miage1.gestionMagasin.app;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

import Miage1.gestionMagasin.employes.Caissier;
import Miage1.gestionMagasin.employes.Employe;
import Miage1.gestionMagasin.employes.Responsable;
import Miage1.gestionMagasin.employes.Vendeur;
import Miage1.gestionMagasin.exceptions.ExceptionDateInvalide;
import Miage1.gestionMagasin.exceptions.ExceptionMagasinPlein;
import Miage1.gestionMagasin.exceptions.ExceptionMaxEmployes;
import Miage1.gestionMagasin.exceptions.ExceptionProduitExistant;
import Miage1.gestionMagasin.exceptions.ExceptionPrixInvalide;
import Miage1.gestionMagasin.magasins.GestionMagasin;
import Miage1.gestionMagasin.magasins.Magasin;
import Miage1.gestionMagasin.produits.Produit;
import Miage1.gestionMagasin.produits.ProduitFruit;
import Miage1.gestionMagasin.produits.ProduitLegume;

/** Interface console ; les règles restent déléguées aux objets métier. */
public class ConsoleApplication {
    private final Scanner scanner;
    private final GestionMagasin gestion;

    public ConsoleApplication(Scanner scanner, GestionMagasin gestion) {
        this.scanner = scanner;
        this.gestion = gestion;
    }

    public void lancer() {
        boolean continuer = true;
        while (continuer) {
            afficherMenu();
            switch (lireEntier("Choix : ")) {
                case 1 -> creerMagasin();
                case 2 -> afficherMagasins();
                case 3 -> ajouterProduit();
                case 4 -> rechercherProduit();
                case 5 -> modifierProduit();
                case 6 -> supprimerProduit();
                case 7 -> ajouterEmploye();
                case 8 -> afficherEmployes();
                case 9 -> afficherStatistiques();
                case 10 -> afficherProduitsExpires();
                case 0 -> continuer = false;
                default -> System.out.println("Choix inconnu.");
            }
        }
        System.out.println("Fin de la session. Les données en mémoire sont terminées.");
    }

    private void afficherMenu() {
        System.out.println("\n=== Gestion des magasins ===");
        System.out.println("1. Créer un magasin          2. Afficher les magasins");
        System.out.println("3. Ajouter un produit        4. Rechercher un produit");
        System.out.println("5. Modifier un produit       6. Supprimer un produit");
        System.out.println("7. Ajouter un employé        8. Afficher les employés et salaires");
        System.out.println("9. Statistiques              10. Produits expirés");
        System.out.println("0. Quitter");
    }

    private void creerMagasin() {
        int id = lireEntier("Identifiant : ");
        String nom = lireTexte("Nom : ");
        String adresse = lireTexte("Adresse : ");
        try {
            if (gestion.ajouterMagasin(new Magasin(id, nom, adresse))) {
                System.out.println("Magasin ajouté.");
            } else {
                System.out.println("Un magasin possède déjà cet identifiant.");
            }
        } catch (IllegalArgumentException e) {
            afficherErreur(e);
        }
    }

    private void afficherMagasins() {
        if (gestion.getListeMagasins().taille() == 0) {
            System.out.println("Aucun magasin. Créez-en un avec l'option 1.");
            return;
        }
        for (Magasin magasin : gestion.getListeMagasins()) {
            magasin.afficherMag();
        }
    }

    private void ajouterProduit() {
        Magasin magasin = choisirMagasin();
        if (magasin == null) return;
        try {
            Produit produit = saisirNouveauProduit();
            gestion.ajouterProduit(produit, magasin);
            System.out.println("Produit ajouté au magasin « " + magasin.getNom() + " ».");
        } catch (ExceptionPrixInvalide | ExceptionDateInvalide | ExceptionMagasinPlein | ExceptionProduitExistant | IllegalArgumentException e) {
            afficherErreur(e);
        }
    }

    private Produit saisirNouveauProduit() throws ExceptionPrixInvalide, ExceptionDateInvalide {
        System.out.println("Type : 1. Produit standard  2. Fruit  3. Légume");
        int type = lireEntierDansIntervalle("Type : ", 1, 3);
        int id = lireEntier("Identifiant : ");
        String libelle = lireTexte("Libellé : ");
        String marque = lireTexte("Marque : ");
        double prix = lireDouble("Prix (0 à 1000 MRU) : ");
        double quantite = lireDouble("Quantité : ");
        LocalDate fabrication = lireDate("Date de fabrication (AAAA-MM-JJ) : ");
        LocalDate expiration = lireDate("Date d'expiration (AAAA-MM-JJ) : ");
        if (type == 1) return new Produit(id, libelle, marque, prix, quantite, fabrication, expiration);
        String mois = lireTexte("Mois de récolte (ex. Janvier) : ");
        if (type == 2) return new ProduitFruit(id, libelle, marque, prix, quantite, fabrication, expiration, mois);
        return new ProduitLegume(id, libelle, marque, prix, quantite, fabrication, expiration, mois);
    }

    private void rechercherProduit() {
        Magasin magasin = choisirMagasin();
        if (magasin == null) return;
        int id = lireEntier("Identifiant du produit : ");
        Produit produit = magasin.getListeProduits().rechercherParId(id);
        if (produit == null) System.out.println("Produit introuvable dans ce magasin.");
        else produit.afficher();
    }

    private void modifierProduit() {
        Magasin magasin = choisirMagasin();
        if (magasin == null) return;
        int id = lireEntier("Identifiant du produit à modifier : ");
        Produit produit = magasin.getListeProduits().rechercherParId(id);
        if (produit == null) {
            System.out.println("Produit introuvable dans ce magasin.");
            return;
        }
        System.out.println("Valeurs actuelles :");
        produit.afficher();
        try {
            String libelle = lireTexte("Nouveau libellé : ");
            String marque = lireTexte("Nouvelle marque : ");
            double prix = lireDouble("Nouveau prix : ");
            double quantite = lireDouble("Nouvelle quantité : ");
            LocalDate fabrication = lireDate("Nouvelle fabrication (AAAA-MM-JJ) : ");
            LocalDate expiration = lireDate("Nouvelle expiration (AAAA-MM-JJ) : ");
            String mois = produit instanceof ProduitFruit
                    ? lireTexte("Nouveau mois de récolte : ") : null;

            // Valider toutes les nouvelles valeurs avant de toucher au produit stocké.
            if (produit instanceof ProduitLegume) {
                new ProduitLegume(id, libelle, marque, prix, quantite, fabrication, expiration, mois);
            } else if (produit instanceof ProduitFruit) {
                new ProduitFruit(id, libelle, marque, prix, quantite, fabrication, expiration, mois);
            } else {
                new Produit(id, libelle, marque, prix, quantite, fabrication, expiration);
            }
            produit.setLibelle(libelle);
            produit.setMarque(marque);
            produit.setPrix(prix);
            produit.setQuantite(quantite);
            produit.setDates(fabrication, expiration);
            if (produit instanceof ProduitFruit fruit) fruit.setMoisRecolte(mois);
            System.out.println("Produit modifié :");
            produit.afficher();
        } catch (ExceptionPrixInvalide | ExceptionDateInvalide | IllegalArgumentException e) {
            afficherErreur(e);
        }
    }

    private void supprimerProduit() {
        Magasin magasin = choisirMagasin();
        if (magasin == null) return;
        int id = lireEntier("Identifiant du produit à supprimer : ");
        if (gestion.delProduit(new Produit(id, "", ""), magasin)) System.out.println("Produit supprimé.");
        else System.out.println("Produit introuvable dans ce magasin.");
    }

    private void ajouterEmploye() {
        Magasin magasin = choisirMagasin();
        if (magasin == null) return;
        System.out.println("Catégorie : 1. Caissier  2. Vendeur  3. Responsable");
        int categorie = lireEntierDansIntervalle("Catégorie : ", 1, 3);
        int id = lireEntier("Identifiant : ");
        String nom = lireTexte("Nom : ");
        String adresse = lireTexte("Adresse : ");
        double heures = lireDouble("Nombre d'heures : ");
        try {
            Employe employe;
            if (categorie == 1) {
                employe = new Caissier(id, nom, adresse, heures, lireEntier("Numéro de caisse : "));
            } else if (categorie == 2) {
                employe = new Vendeur(id, nom, adresse, heures, lireDouble("Taux de vente (%) : "));
            } else {
                employe = new Responsable(id, nom, adresse, heures, lireDouble("Prime (MRU) : "));
            }
            magasin.ajouterEmploye(employe);
            System.out.println("Employé ajouté. Salaire calculé : " + employe.calculerSalaire() + " MRU");
        } catch (ExceptionMaxEmployes | IllegalArgumentException e) {
            afficherErreur(e);
        }
    }

    private void afficherEmployes() {
        Magasin magasin = choisirMagasin();
        if (magasin == null) return;
        if (magasin.getListeEmployes().isEmpty()) {
            System.out.println("Ce magasin n'a aucun employé.");
            return;
        }
        for (Employe employe : magasin.getListeEmployes()) employe.afficher();
    }

    private void afficherStatistiques() {
        Magasin magasin = choisirMagasin();
        if (magasin == null) return;
        System.out.println("Nombre de produits : " + magasin.getListeProduits().taille());
        System.out.println("Stock de fruits : " + magasin.calculStock());
        System.out.println("Prix moyen : " + gestion.calculerPrixMoyen(magasin) + " MRU");
        Produit plusCher = gestion.getProduitLePlusCher(magasin);
        System.out.println("Produit le plus cher : " + (plusCher == null ? "aucun" : plusCher));
        System.out.println("Nombre total de produits (tous magasins) : " + gestion.nombreTotalProduits());
        Magasin plusGrand = gestion.getAllMax();
        System.out.println("Magasin avec le plus de produits : " + (plusGrand == null ? "aucun" : plusGrand.getNom()));
    }

    private void afficherProduitsExpires() {
        gestion.ExpiredProduits(gestion.getListeMagasins());
    }

    private Magasin choisirMagasin() {
        if (gestion.getListeMagasins().taille() == 0) {
            System.out.println("Aucun magasin disponible. Créez d'abord un magasin.");
            return null;
        }
        System.out.println("Magasins disponibles :");
        for (Magasin magasin : gestion.getListeMagasins()) {
            System.out.printf("  %d — %s (%s)%n", magasin.getId(), magasin.getNom(), magasin.getAdresse());
        }
        int id = lireEntier("Identifiant du magasin : ");
        for (Magasin magasin : gestion.getListeMagasins()) {
            if (magasin.getId() == id) return magasin;
        }
        System.out.println("Magasin introuvable.");
        return null;
    }

    private String lireTexte(String invite) {
        while (true) {
            System.out.print(invite);
            String texte = scanner.nextLine().trim();
            if (!texte.isEmpty()) return texte;
            System.out.println("La valeur ne peut pas être vide.");
        }
    }

    private int lireEntier(String invite) {
        while (true) {
            System.out.print(invite);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Entrez un nombre entier valide."); }
        }
    }

    private int lireEntierDansIntervalle(String invite, int minimum, int maximum) {
        while (true) {
            int valeur = lireEntier(invite);
            if (valeur >= minimum && valeur <= maximum) return valeur;
            System.out.println("Choisissez une valeur entre " + minimum + " et " + maximum + ".");
        }
    }

    private double lireDouble(String invite) {
        while (true) {
            System.out.print(invite);
            String entree = scanner.nextLine().trim().replace(',', '.');
            try {
                double valeur = Double.parseDouble(entree);
                if (Double.isFinite(valeur)) return valeur;
            } catch (NumberFormatException ignored) { /* Une nouvelle saisie sera demandée. */ }
            System.out.println("Entrez un nombre décimal valide.");
        }
    }

    private LocalDate lireDate(String invite) {
        while (true) {
            System.out.print(invite);
            try { return LocalDate.parse(scanner.nextLine().trim()); }
            catch (DateTimeParseException e) { System.out.println("Date invalide. Format attendu : AAAA-MM-JJ."); }
        }
    }

    private void afficherErreur(Exception e) {
        System.out.println("Opération impossible : " + e.getMessage());
    }
}
