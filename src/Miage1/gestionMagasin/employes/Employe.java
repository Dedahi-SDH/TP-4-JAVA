package Miage1.gestionMagasin.employes;
public abstract class Employe {
 private int id; private String nom; private String adresse; private double nbrHeures;
 protected Employe(){} protected Employe(int id,String nom,String adresse,double heures){this.id=id;this.nom=nom;this.adresse=adresse;setNbrHeures(heures);}
 public int getId(){return id;}public void setId(int id){this.id=id;}public String getNom(){return nom;}public void setNom(String n){nom=n;}public String getAdresse(){return adresse;}public void setAdresse(String a){adresse=a;}public double getNbrHeures(){return nbrHeures;}public void setNbrHeures(double h){if(!Double.isFinite(h)||h<0)throw new IllegalArgumentException("Nombre d'heures invalide.");nbrHeures=h;}
 public void afficher(){System.out.printf("%s{id=%d, nom='%s', adresse='%s', heures=%.2f, salaire=%.2f MRU}%n",getClass().getSimpleName(),id,nom,adresse,nbrHeures,calculerSalaire());}
 public abstract double calculerSalaire();
}
