package Miage1.gestionMagasin.magasins;
import java.time.LocalDate;import Miage1.gestionMagasin.produits.*;import Miage1.gestionMagasin.exceptions.*;
public class GestionMagasin {
 private final ListMag listeMagasins;public GestionMagasin(){this(new ListMag());}public GestionMagasin(ListMag l){if(l==null)throw new IllegalArgumentException("Liste nulle.");listeMagasins=l;}public ListMag getListeMagasins(){return listeMagasins;}
 public boolean ajouterMagasin(Magasin m){for(Magasin x:listeMagasins)if(x.getId()==m.getId())return false;listeMagasins.ajouter(m);return true;}
 public boolean comparer(Produit a,Produit b){return a!=null&&b!=null&&a.getId()==b.getId();}
 public boolean chercherProduit(Produit p,Magasin m){return m!=null&&m.getListeProduits().rechercher(p)!=null;}
 public int chercherProduit(Produit p){for(Magasin m:listeMagasins)if(chercherProduit(p,m))return m.getId();return -1;}
 public boolean delProduit(Produit p,Magasin m){return m!=null&&m.supprimerProduit(p);}
 public Magasin getTwoMax(Magasin a,Magasin b){return a.getListeProduits().taille()>=b.getListeProduits().taille()?a:b;}
 public Magasin getAllMax(){Magasin max=null;for(Magasin m:listeMagasins)max=max==null?m:getTwoMax(max,m);return max;}
 public Produit getProduitLePlusCher(Magasin m){return m.getProduitLePlusCher();}public double calculerPrixMoyen(Magasin m){return m.calculerPrixMoyen();}
 public void ajouterProduit(Produit p,Magasin m)throws ExceptionMagasinPlein,ExceptionProduitExistant{m.ajouterProduit(p);}
 public boolean estExpire(Produit p){return p.getDateExpiration()!=null&&p.getDateExpiration().isBefore(LocalDate.now());}
 public void ExpiredProduits(ListMag lm){for(Magasin m:lm){System.out.println("Produits expirés — "+m.getNom()+" :");for(Produit p:m.getListeProduits())if(estExpire(p))p.afficher();}}
 public int nombreTotalProduits(){int n=0;for(Magasin m:listeMagasins)n+=m.getListeProduits().taille();return n;}
 public int calculerNombreTotalProduits(){return nombreTotalProduits();}
}
