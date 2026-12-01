package Miage1.gestionMagasin.produits;
import java.time.LocalDate;
import Miage1.gestionMagasin.exceptions.ExceptionDateInvalide;
import Miage1.gestionMagasin.exceptions.ExceptionPrixInvalide;

/** Produit générique du magasin ; les contrôles sont aussi appliqués par les setters. */
public class Produit {
    private int id; private String libelle; private String marque; private double prix; private double quantite;
    private LocalDate dateFabrication; private LocalDate dateExpiration;
    public Produit() { }
    public Produit(int id, String libelle, String marque) { this.id=id; this.libelle=libelle; this.marque=marque; }
    public Produit(int id, String libelle, String marque, double prix) throws ExceptionPrixInvalide { this(id,libelle,marque); setPrix(prix); }
    public Produit(int id, String libelle, String marque, double prix, double quantite, LocalDate fabrication, LocalDate expiration) throws ExceptionPrixInvalide, ExceptionDateInvalide {
        this(id,libelle,marque,prix); this.quantite=quantite; setDates(fabrication,expiration);
    }
    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getLibelle(){return libelle;} public void setLibelle(String libelle){this.libelle=libelle;}
    public String getMarque(){return marque;} public void setMarque(String marque){this.marque=marque;}
    public double getPrix(){return prix;} public void setPrix(double prix) throws ExceptionPrixInvalide { if(!Double.isFinite(prix)||prix<0||prix>1000) throw new ExceptionPrixInvalide("Le prix doit être compris entre 0 et 1000."); this.prix=prix; }
    public double getQuantite(){return quantite;} public void setQuantite(double quantite){if(!Double.isFinite(quantite)||quantite<0) throw new IllegalArgumentException("La quantité doit être positive."); this.quantite=quantite;}
    public LocalDate getDateFabrication(){return dateFabrication;} public void setDateFabrication(LocalDate d) throws ExceptionDateInvalide { verifierDates(d,dateExpiration); dateFabrication=d; }
    public LocalDate getDateExpiration(){return dateExpiration;} public void setDateExpiration(LocalDate d) throws ExceptionDateInvalide { verifierDates(dateFabrication,d); dateExpiration=d; }
    public void setDates(LocalDate fabrication, LocalDate expiration) throws ExceptionDateInvalide { verifierDates(fabrication,expiration); dateFabrication=fabrication; dateExpiration=expiration; }
    private void verifierDates(LocalDate f, LocalDate e) throws ExceptionDateInvalide { if(f!=null&&e!=null&&!e.isAfter(f)) throw new ExceptionDateInvalide("L'expiration doit suivre la fabrication."); }
    public String determinerTypeProduit(){return "Produit";}
    public void afficher(){System.out.println(this);}
    @Override public String toString(){return String.format("%s{id=%d, libellé='%s', marque='%s', prix=%.2f MRU, quantité=%.2f, fabrication=%s, expiration=%s}",determinerTypeProduit(),id,libelle,marque,prix,quantite,dateFabrication,dateExpiration);}
}
