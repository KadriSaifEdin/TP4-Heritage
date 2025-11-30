package tn.tuniprob.gestionmagasin;

public class Employe{
    double salaire;
    int identifiant,nbr_heures;
    String nom,adresse;


    public Employe(){}
    public Employe(int identifiant,int nbr_heures,String nom,String adresse){
        this.identifiant=identifiant;
        this.nbr_heures=nbr_heures;
        this.nom=nom;
        this.adresse=adresse;
    }
    public void aff(){}
    public void calculer_salaire(){}
}
