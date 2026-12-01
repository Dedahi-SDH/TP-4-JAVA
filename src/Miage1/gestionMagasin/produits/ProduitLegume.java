package Miage1.gestionMagasin.produits;
import java.time.LocalDate;
import Miage1.gestionMagasin.exceptions.ExceptionPrixInvalide;
import Miage1.gestionMagasin.exceptions.ExceptionDateInvalide;
public class ProduitLegume extends Produit implements ICritere {
    private String moisRecolte;
    public ProduitLegume(){super();}
    public ProduitLegume(int id,String libelle,String marque,double prix,double quantite,LocalDate f,LocalDate e,String mois) throws ExceptionPrixInvalide,ExceptionDateInvalide {super(id,libelle,marque,prix,quantite,f,e);setMoisRecolte(mois);}
    public String getMoisRecolte(){return moisRecolte;} public void setMoisRecolte(String mois){ProduitFruit.normaliserMois(mois);moisRecolte=mois.trim();}
    @Override public String determinerTypeProduit(){return "Légume";}
    @Override public boolean estFrais(String mois){int actuel=ProduitFruit.moisNumero(mois), recolte=ProduitFruit.moisNumero(getMoisRecolte());return actuel==recolte||actuel==recolte%12+1;}
}
