package tn.tuniprob.gestionmagasin;

import java.util.Scanner;

public class test{
    public static void main(String[]args){

        //Exercice 1
        //Scanner input = new Scanner(System.in);
        //produit produit_vide = new produit();
        //produit p1 = new produit(1021, "Lait", "Delice");
        //p1.set_Date(1,2,2026);
        //produit p2 = new produit(2510, "Yaourt", "Vitalait");
        //p2.set_Date(10,12,2026);
        //produit p3 = new produit(3250, "Tomate", "Sicam", 1.200);
        //p3.set_Date(31,10,2025);
        //p1.afficher();
        //p2.afficher();
        //p3.afficher();
        //p1.set_prix(0.700);
        //p2.set_prix(550);
        //System.out.println(" ");
        //p1.afficher();
        //p2.afficher();
        //System.out.println(" ");
        //System.out.println(p1);
        //System.out.println(p1.toString());
        //System.out.println(p2.toString());
        //System.out.println(p3.toString());
        //System.out.println(" ");

        //Exercice 2
        //System.out.println("Exercice 2");
        //magasin m1 = new magasin(1, "@a");
        //magasin m2 = new magasin(2, "@b");
        //m1.remplir(2);
        //m2.remplir(1);
        //m1.afficher();
        //System.out.println(" ");
        //m2.afficher();
        //System.out.println(" ");
        //magasin.calculate_total();
        //System.out.println("nombre totale des magasins est: "+magasin.set_total());

        //Exercice 3
        //System.out.println(" ");
        //System.out.println("Exercice 3");
        //produit s=new produit(1,"az",250);
        //produit x=new produit(1,"az",250);
        //s.comparer(x);
        //produit p=new produit(1,"a",10);
        //produit n=new produit(1,"a",10);
        //produit.comparer(p,n);
        //produit e=new produit(1,"a",10);
        //System.out.println("la place de ce produit est dans la case de tableau numéro: "+m1.chercher(p));
        //m1.supprimer_Produit(e);
        //m1.afficher();
        //magasin.aff_magasin(m1,m2);}

    //Ecercice 4

        magasin Carrefour=new magasin(1,"Centre-Ville");
        Carrefour.e[0]=new Caissier(2,188,"ahmed","tounes",1);
        Carrefour.x++;
        Carrefour.e[1]=new Caissier(3,175,"marwa","tounes",2);
        Carrefour.x++;
        Carrefour.e[2]=new Vendeur(4,30,"mostfa","tounes",100);
        Carrefour.x++;
        Carrefour.e[3]=new Responsable(1,166,"malek","tounes",300.0);
        Carrefour.x++;

        magasin Monoprix=new magasin(2,"Menzah");
        Monoprix.e[0]=new Caissier(2,180,"nour","tounes",1);
        Monoprix.x++;
        Monoprix.e[1]=new Vendeur(3,35,"anwer","tounes",88);
        Monoprix.x++;
        Monoprix.e[2]=new Vendeur(4,25,"khaled","tounes",53);
        Monoprix.x++;
        Monoprix.e[3]=new Vendeur(5,41,"mohamed","tounes",100);
        Monoprix.x++;
        Monoprix.e[4]=new Responsable(1,140,"tarek","tounes",250.0);
        Monoprix.x++;

        Carrefour.afficher_les_employee();
        Monoprix.afficher_les_employee();

        Carrefour.ajoute_produit(1,"chocotome","chocotome",1800);
        Monoprix.ajoute_produit(1,"chocotome","chocotome",1800);

        Carrefour.aff_totale();
        Monoprix.aff_totale();

        Carrefour.aff_salaire();
        Monoprix.aff_salaire();
    }
    }





