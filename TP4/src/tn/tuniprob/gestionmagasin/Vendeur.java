package tn.tuniprob.gestionmagasin;

public class Vendeur extends Employe{
    double tauxDeVente;
    public Vendeur(int identifiant,int nbr_heures,String nom,String adresse,double tauxDeVente){
        super(identifiant,nbr_heures,nom,adresse);
        this.tauxDeVente=tauxDeVente;

    }
    public void aff(){
        System.out.println(" identifiant :"+identifiant+" nbr_heures :"+nbr_heures+" nom :"+nom+" adresse :"+adresse+" tauxDeVente :"+tauxDeVente);}

    public void calculer_salaire(){
        salaire=450*(tauxDeVente/100);}

}