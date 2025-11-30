package tn.tuniprob.gestionmagasin;

import java.util.Scanner;

public class produit{
    Scanner input=new Scanner(System.in);
    private int id,jour,mois,annee;
    private String libelle,marque;
    private double prix;
    public produit(){/*vide*/}
    public produit(int id,String libelle,String marque){
        this.id=id;
        this.libelle=libelle;
        this.marque=marque;
    }
    public int get_id(){
        return id;
    }

    public String get_libelle(){
        return libelle;
    }
    public double get_prix(){
        return prix;
    }
    public produit(int id,String libelle,double prix){
        this.id=id;
        this.libelle=libelle;
        this.prix=prix;
    }
    public produit(int id,String libelle,String marque,double prix){
        this.id=id;
        this.libelle=libelle;
        this.marque=marque;
        this.prix=prix;
    }
    public void afficher(){
        System.out.println("les données de ce produit est: "+id+" et la libelle: "+libelle+" et la marque: "+marque+" et le prix: "+prix);
    }
    public void affichage(){
        System.out.println("ce produit : id: "+id+" libelle: "+libelle+" prix: "+prix);
    }
    public void set_jour(int jour){
        this.jour=jour;
    }
    public void set_mois(int mois){
        this.mois=mois;
    }
    public void set_annee(int annee){
        this.annee=annee;
    }
    public int get_jour(){
        return jour;
    }
    public int get_mois(){
        return mois;
    }
    public int get_annee(){
        return annee;
    }
    public void set_prix(double prix){
        this.prix=prix;
    }

    public void set_Date(int jour,int mois,int annee){
        Scanner input=new Scanner(System.in);
            this.jour=jour;
            this.mois=mois;
            this.annee=annee;
        }
    public String get_Date(){
        return "jour:"+jour+"mois:"+mois+" annee:"+annee;
    }
    public String toString(){
        return "id: "+id+" libelle: "+libelle+" marque: "+marque+" prix: "+prix+" Date de fin: "+jour+"/"+mois+"/"+annee;}

    public void comparer(produit p){
        if(p.get_id()==this.get_id()  && p.get_libelle().equals(this.libelle) && p.get_prix()==this.prix){
            System.out.println("les deux produit sont edentique");}}

    static void comparer(produit p,produit n){
        if(p.get_id()==n.get_id()&&p.get_libelle().equals(n.get_libelle())&&p.get_prix()==n.get_prix()){
            System.out.println("les deux produit sont edentique");}}}
