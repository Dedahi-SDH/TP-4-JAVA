package Miage1.gestionMagasin.produits;
import java.util.Locale;
import java.util.Map;
import java.util.HashMap;
import Miage1.gestionMagasin.exceptions.ExceptionPrixInvalide;
import Miage1.gestionMagasin.exceptions.ExceptionDateInvalide;
import java.time.LocalDate;
public class ProduitFruit extends Produit implements ICritere {
    private String moisRecolte;
    public ProduitFruit(){super();}
    public ProduitFruit(int id,String libelle,String marque,double prix,double quantite,LocalDate f,LocalDate e,String mois) throws ExceptionPrixInvalide,ExceptionDateInvalide {super(id,libelle,marque,prix,quantite,f,e);setMoisRecolte(mois);}
    public String getMoisRecolte(){return moisRecolte;} public void setMoisRecolte(String mois){normaliserMois(mois);moisRecolte=mois.trim();}
    public String determinerTypeProduit(){return "Fruit";}
    public boolean estFrais(String mois){int m=moisNumero(mois);return m==moisNumero(moisRecolte);}
    static int moisNumero(String s){normaliserMois(s);return moisMap().get(s.trim().toLowerCase(Locale.ROOT));}
    static void normaliserMois(String s){if(s==null||!moisMap().containsKey(s.trim().toLowerCase(Locale.ROOT)))throw new IllegalArgumentException("Mois invalide : "+s);}
    static Map<String,Integer> moisMap(){Map<String,Integer> m=new HashMap<>();String[] a={"janvier","février","mars","avril","mai","juin","juillet","août","septembre","octobre","novembre","décembre"};for(int i=0;i<a.length;i++)m.put(a[i],i+1);return m;}
}
