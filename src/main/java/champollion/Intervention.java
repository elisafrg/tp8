package champollion;

import java.time.LocalDate;

public class Intervention {
    private final LocalDate debut;
    private final int duree;
    private boolean annulee = false;
    private final int heureDebut;
    private final Salle lieu;
    private final UE matiere;
    private final Enseignant intervenant;
    private final TypeIntervention type;

    public Intervention(LocalDate debut, int duree, boolean annulee, int heureDebut, Salle lieu, UE matiere, Enseignant intervenant, TypeIntervention type) {
        this.debut = debut;
        this.duree = duree;
        this.annulee = annulee;
        this.heureDebut = heureDebut;
        this.lieu = lieu;
        this.matiere = matiere;
        this.intervenant = intervenant;
        this.type = type;
    }

    public LocalDate getDebut() {
        return debut;
    }

    public int getDuree() {
        return duree;
    }

    public boolean isAnnulee() {
        return annulee;
    }

    public void setAnnulee(boolean annulee) {
        this.annulee = annulee;
    }

    public int getHeureDebut() {
        return heureDebut;
    }

    public Salle getLieu() {
        return lieu;
    }

    public UE getMatiere() {
        return matiere;
    }

    public Enseignant getIntervenant() {
        return intervenant;
    }

    public TypeIntervention getType() {
        return type;
    }
}
