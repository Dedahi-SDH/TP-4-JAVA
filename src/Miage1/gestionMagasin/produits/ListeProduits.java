package Miage1.gestionMagasin.produits;
import java.util.LinkedList;
import java.util.Iterator;
public class ListeProduits implements Iterable<Produit> {
 private final LinkedList<Produit> produits=new LinkedList<>();
 public void ajouter(Produit p){if(p==null)throw new IllegalArgumentException("Produit nul.");produits.addLast(p);}
 public boolean supprimer(Produit p){if(p==null)return false;for(Iterator<Produit> i=produits.iterator();i.hasNext();)if(i.next().getId()==p.getId()){i.remove();return true;}return false;}
 public Produit rechercher(Produit p){if(p==null)return null;for(Produit x:produits)if(x.getId()==p.getId())return x;return null;}
 public Produit rechercherParId(int id){for(Produit x:produits)if(x.getId()==id)return x;return null;}
 public int taille(){return produits.size();} public int getNombreProduits(){return produits.size();} public boolean estVide(){return produits.isEmpty();}
 public LinkedList<Produit> getProduits(){return new LinkedList<>(produits);}
 public Iterator<Produit> iterator(){return getProduits().iterator();}
}
