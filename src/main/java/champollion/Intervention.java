package champollion;

import java.time.LocalDate;

public class Intervention {
    public final LocalDate date;
    public final int duree;
    public final boolean annulee;
    public final int heureDebut;
    public final UE ue;
    public final TypeIntervention type;

    public Intervention(LocalDate date, int duree, boolean annulee, int heureDebut, UE ue, TypeIntervention type) {
        this.date = date;
        this.duree = duree;
        this.annulee = annulee;
        this.heureDebut = heureDebut;
        this.ue = ue;
        this.type = type;
    }
}
