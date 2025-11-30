package tn.tuniprob.gestionmagasin;

import java.util.Scanner;

public class magasin{
    Employe[] e=new Employe[20];
    int x=0;

    public void afficher_les_employee(){
        for(int i=0;i<x;i++){
            e[i].aff();}
        System.out.println(" ");
    }

    public void ajoute_produit(int id,String libelle,String marque,double prix){
        ensemble[nombre]=new produit(id,libelle,marque,prix);
        nombre++;}

    public void aff_totale(){
        System.out.println("identifiant: "+identifiant);
        System.out.println("adresse: "+adresse);
        System.out.println("Capacite: "+Capacite);
        System.out.println("les produits: ");
        for (int i= 0; i < nombre; i++) {
            ensemble[i].affichage();}
        for(int i=0;i<x;i++){
            e[i].aff();}
        System.out.println(" ");
    }

    public void aff_salaire(){
        for (int i=0;i<x;i++){
            e[i].calculer_salaire();
            System.out.printf("la salaire de l'employe n %d: ",i+1);
            System.out.println(e[i].salaire);}
        System.out.println(" ");
    }

    Scanner input = new Scanner(System.in);
        private int identifiant;
        private String adresse;
        private int Capacite=50;
        private produit[] ensemble=new produit[Capacite];
        private int nombre;
        static int totale;

        public magasin(int identifiant,String adresse){
            this.identifiant=identifiant;
            this.adresse=adresse;}
        public int get_Capacite(){
            return Capacite;}

        public int get_nombre(){
            return nombre;}

        public void remplir(int nombre){
            while(nombre>Capacite || nombre<1){
                System.out.println("donner la nombre des produits inferieur a 50: ");
                nombre=input.nextInt();}
            this.nombre=nombre;
            System.out.println("donner les produit de cette magasin: ");
            int n=0;
            for(int i=0;i<nombre;i++) {
                System.out.printf("le produit numéro %d: \n",i+1);
                System.out.println("donner l'id: ");
                int x = input.nextInt();
                while(x<0){
                    System.out.println("donner l'id: ");
                    x = input.nextInt();}
                System.out.println("donner le nom de produit: ");
                String y=input.next();
                System.out.println("donner le prix: ");
                double z = input.nextDouble();
                while(z<0.0){
                    System.out.println("donner le prix: ");
                    z = input.nextInt();}
                if(n>0){
                for(int s=0;s<n;s++){
                        while(x==ensemble[s].get_id()&&y.equals(ensemble[s].get_libelle())&&z==ensemble[s].get_prix()){
                            System.out.println("le produit est déja existe");
                            System.out.println("donner l'id: ");
                            x=input.nextInt();
                            System.out.println("donner le nom de produit: ");
                            y=input.next();
                            System.out.println("donner le prix: ");
                            z = input.nextDouble();}}}
                n++;
                ensemble[i] = new produit(x, y, z);
                System.out.println(" ");}}

        public void afficher(){
            System.out.println("identifiant: "+identifiant);
            System.out.println("adresse: "+adresse);
            System.out.println("Capacite: "+Capacite);
            System.out.println("les produits: ");
            for (int i = 0; i < nombre; i++) {
                ensemble[i].affichage();}
            System.out.println(" ");}

        public static void calculate_total(){
             Scanner input=new Scanner(System.in);
             System.out.println("donner le nombre des magasins disponibles: ");
             int n=input.nextInt();
             for(int i=0;i<n;i++) {
                 System.out.printf("donner la taille de magasin numéro %d: ",i+1);
                 int x=input.nextInt();
                 totale+=x;}
             System.out.println(" ");}

        public static int set_total(){
            return totale;}

        public int chercher(produit p){
            for(int i=0;i<nombre;i++){
                if(this.ensemble[i].get_id()==p.get_id() && this.ensemble[i].get_libelle().equals(p.get_libelle())&&this.ensemble[i].get_prix()==p.get_prix()){
                    return i;}}
            return -1;
        }

    public void supprimer_Produit(produit p) {
        int place = chercher(p);
        if (place == -1) {
            System.out.println("Produit introuvable dans ce magasin");
            return;}
        for (int i = place; i < nombre - 1; i++) {
            ensemble[i] = ensemble[i + 1];}
        ensemble[nombre - 1] = null;
        nombre--;
        System.out.println("Produit supprimé");}

    public static void aff_magasin(magasin p,magasin n){
            if(p.get_nombre()>n.get_nombre()){
                p.afficher();}
            else if (p.get_nombre()==n.get_nombre()) {
                System.out.println("les produits de la 1ére magasin: ");
                p.afficher();
                System.out.println(" ");
                System.out.println("les produits de la 2éme magasin: ");
                n.afficher();}
            else{
                n.afficher();}
        }

    }
