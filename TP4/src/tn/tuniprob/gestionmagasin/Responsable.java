package tn.tuniprob.gestionmagasin;


public class Responsable extends Employe{
    double prime;
    public Responsable(int identifiant,int nbr_heures,String nom,String adresse,double prime){
        super(identifiant,nbr_heures,nom,adresse);
        this.prime=prime;

    }
    public void aff(){
        System.out.println(" identifiant :"+identifiant+" nbr_heures :"+nbr_heures+" nom :"+nom+" adresse :"+adresse+" prime :"+prime);}

    public void calculer_salaire(){
        if(nbr_heures>160){
            int heures_sup=nbr_heures-160;
            salaire=(160*10)+(heures_sup*12)+prime;}
        else if(nbr_heures==160){
            salaire=(160*10)+prime;}
        else{
            salaire=(nbr_heures*10)+prime;}}

}