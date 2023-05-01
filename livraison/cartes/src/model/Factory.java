package model;


public class Factory {
	
 public static Paquet jeu32(){
    Paquet p = new Paquet();
     for(String color : p.couleur){
         for(String form : p.forme32){
             Carte c = new Carte(form,color);
             p.list.add(c);
         }
     }
     return p;
}
 
 public static Paquet jeu52(){
    Paquet p = new Paquet();
     for(String color : p.couleur){
         for(String form : p.forme52){
             Carte c = new Carte(form,color);
             p.list.add(c);
                      }
     }
     return p;
 }
 public static Paquet getEmptyPaquet(){
       
    Paquet p = new Paquet();        
    return p;
 }
    

}