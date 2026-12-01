package Miage1.gestionMagasin.magasins;
import java.util.ArrayList;import java.util.List;
import Miage1.gestionMagasin.produits.*;import Miage1.gestionMagasin.employes.Employe;import Miage1.gestionMagasin.exceptions.*;
public class Magasin {
 private int id;private String nom;private String adresse;private int capacite;private final ListeProduits listeProduits=new ListeProduits();private final ArrayList<Employe> listeEmployes=new ArrayList<>();
 public Magasin(){this(0,"","",5);}public Magasin(int id,String nom,String adresse){this(id,nom,adresse,5);}public Magasin(int id,String nom,String adresse,int capacite){if(capacite<0||capacite>5)throw new IllegalArgumentException("La capacité maximale est 5.");this.id=id;this.nom=nom;this.adresse=adresse;this.capacite=capacite;}
 public int getId(){return id;}public void setId(int i){id=i;}public String getNom(){return nom;}public void setNom(String n){nom=n;}public String getAdresse(){return adresse;}public void setAdresse(String a){adresse=a;}public int getCapacite(){return capacite;}public void setCapacite(int c){if(c<0||c>5||c<listeProduits.taille())throw new IllegalArgumentException("Capacité invalide.");capacite=c;}public ListeProduits getListeProduits(){return listeProduits;}public List<Employe> getListeEmployes(){return new ArrayList<>(listeEmployes);}
 public void ajouterProduit(Produit p)throws ExceptionMagasinPlein,ExceptionProduitExistant{if(listeProduits.rechercher(p)!=null)throw new ExceptionProduitExistant("Produit déjà présent : "+p.getId());if(listeProduits.taille()>=capacite)throw new ExceptionMagasinPlein("Le magasin "+nom+" est plein.");listeProduits.ajouter(p);}
 public boolean supprimerProduit(Produit p){return listeProduits.supprimer(p);}
 public void ajouterEmploye(Employe e)throws ExceptionMaxEmployes{if(e==null)throw new IllegalArgumentException("Employé nul.");if(listeEmployes.size()>=5)throw new ExceptionMaxEmployes("Le magasin ne peut pas dépasser 5 employés.");listeEmployes.add(e);}
 public void afficherMag(){System.out.printf("Magasin %d — %s, %s (capacité %d)%nProduits :%n",id,nom,adresse,capacite);for(Produit p:listeProduits)p.afficher();System.out.println("Employés :");for(Employe e:listeEmployes)e.afficher();}
 public double calculStock(){double total=0;for(Produit p:listeProduits)if(p instanceof ProduitFruit)total+=p.getQuantite();return total;}
 public Produit getProduitLePlusCher(){Produit max=null;for(Produit p:listeProduits)if(max==null||p.getPrix()>max.getPrix())max=p;return max;}
 public double calculerPrixMoyen(){if(listeProduits.estVide())return 0;double s=0;for(Produit p:listeProduits)s+=p.getPrix();return s/listeProduits.taille();}
}
