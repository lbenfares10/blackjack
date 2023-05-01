package model;
import java.util.*;


public class MainClass {
	public static void main(String[] args) {
		Carte c1=new Carte("as","pique");
		Carte c2=new Carte("a","pue");
		Carte c3=new Carte("b","ue");
		Carte c4=new Carte("a","p");

		//System.out.println(c1.toString());
		ArrayList<Carte> l=new ArrayList<>();
		Paquet p=new Paquet();
		// for(int i=0;i<=32;i++)
		// {
		// 	p.addFirst(new Carte("as","pique"));
		// }
		// l=p.getList();
		// System.out.println(p.getList().size());
		// for(int i=0;i<=32;i++)
		// {
		// 	System.out.println(l.get(i).toString()+"l index "+i);
		// }
		p.addFirst(c2);
		p.addFirst(c3);
		p.addFirst(c4);
		p.addLast(c1);
		p.addLast(c1);
		p.addLast(c1);
		p.addLast(c1);
		p.addLast(c1);

		//p.melanger();
		l=p.getList();
		// for(int i=0;i<p.getList().size();i++)
		// {
		// 	System.out.println(l.get(i).toString()+"l index "+i);
		// }

		
		//System.out.println(c.toString());
		//int index = (int) (Math.random() * ( (p.getList().size()-3)-3));
		//System.out.println(index);

	}
}
