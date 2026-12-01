package Miage1.gestionMagasin.magasins;
import java.util.LinkedList;import java.util.Iterator;
public class ListMag implements Iterable<Magasin>{private final LinkedList<Magasin> magasins=new LinkedList<>();public void ajouter(Magasin m){magasins.addLast(m);}public int taille(){return magasins.size();}public Magasin get(int i){return magasins.get(i);}public LinkedList<Magasin> getMagasins(){return new LinkedList<>(magasins);}public Iterator<Magasin> iterator(){return getMagasins().iterator();}}
