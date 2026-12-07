package champollion;

import java.time.LocalDate;

public class Intervention {
    public final LocalDate date ;
    public final int duree ;
    public final boolean annulee ;
    public final int heureDebut ;

    public Intervention(LocalDate date , int duree,boolean annulee , int heureDebut){
        this.annulee = annulee ;
        this.date = date ;
        this.duree = duree ;
        this.heureDebut =heureDebut ;
    }
}
