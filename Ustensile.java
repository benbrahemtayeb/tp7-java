public abstract class Ustensile {
    protected int annee;
    public Ustensile(int annee){
        this.annee=annee;
    }
    public double Calculevaleur(){
        int age=2025-annee;
        if(age<50){
            return 0;
        }
        else{
            return age-50;
        }
    }
    
}
