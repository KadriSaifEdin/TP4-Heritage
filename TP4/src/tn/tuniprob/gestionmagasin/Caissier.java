package tn.tuniprob.gestionmagasin;

public class Caissier extends Employe{
    int numeroDeCaisse;
    public Caissier(int identifiant,int nbr_heures,String nom,String adresse,int numeroDeCaisse){
        super(identifiant,nbr_heures,nom,adresse);
        this.numeroDeCaisse=numeroDeCaisse;

    }
    public void aff(){
        System.out.println("identifiant :"+identifiant+" nbr_heures :"+nbr_heures+" nom :"+nom+" adresse :"+adresse+" numeroDeCaisse :"+numeroDeCaisse);}

    public void calculer_salaire(){
        if(nbr_heures>180){
            int heures_sup=nbr_heures-180;
            salaire=(180*5)+(heures_sup*5.75);}
        else if(nbr_heures==180){
            salaire=(180*5);}
        else{
            salaire=(nbr_heures*5);}}

}