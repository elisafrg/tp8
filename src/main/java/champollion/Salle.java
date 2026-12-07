package champollion;

import java.util.ArrayList;
import java.util.List;

public class Salle {
    private final String intitule;
    private final int capacite;
    private final List<Intervention> occupations = new ArrayList<>();

    public Salle(String intitule, int capacite) {
        this.intitule = intitule;
        this.capacite = capacite;
    }

    public String getIntitule() {
        return intitule;
    }

    public int getCapacite() {
        return capacite;
    }

    public List<Intervention> getOccupations() {
        return occupations;
    }
}
