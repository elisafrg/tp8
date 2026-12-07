package champollion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    public List<UE> Serviceprevu = new ArrayList<>() ;
    public List<TypeIntervention> Interventionplanifiees = new ArrayList<>() ;
    public Map<UE,ServicePrevu> enseignements = new HashMap<>() ;

    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    public int heuresPrevues() {
        double total = 0.0;
        for (ServicePrevu sp : enseignements.values()) {
            total += 1.5 * sp.getVolumeCM() + sp.getVolumeTD() + 0.75 * sp.getVolumeTP();
        }
        return (int) Math.round(total);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée en "heures équivalent TD" Pour
     * le calcul : 1 heure de cours magistral vaut 1,5 h "équivalent TD" 1 heure de TD vaut 1h "équivalent TD" 1 heure
     * de TP vaut 0,75h "équivalent TD"
     *
     * @param ue l'UE concernée
     * @return le nombre total d'heures "équivalent TD" prévues pour cet enseignant, arrondi à l'entier le plus proche
     *
     */
    public int heuresPrevuesPourUE(UE ue) {
            ServicePrevu sp = enseignements.get(ue);
            if (sp == null) {
                return 0;
            }
            return sp.heuresEquivalentTD();
        }

    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        ServicePrevu s = new ServicePrevu(volumeCM,volumeTD,volumeTP);
        enseignements.put(ue, s) ;
    }

}
