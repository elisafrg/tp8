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

    public List<UE> Serviceprevu = new ArrayList<>();
    public List<Intervention> interventionPlanifiees = new ArrayList<>();
    public Map<UE, ServicePrevu> enseignements = new HashMap<>();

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
        ServicePrevu sp = enseignements.get(ue);
        if (sp == null) {
            enseignements.put(ue, new ServicePrevu(volumeCM, volumeTD, volumeTP));
        } else {
            sp.ajoutVolumeCM(volumeCM);
            sp.ajoutVolumeTD(volumeTD);
            sp.ajoutVolumeTP(volumeTP);
        }
    }

    public void ajouteIntervention(Intervention interv) {
        if (interv == null) {
            throw new IllegalArgumentException("L'intervention ne peut pas être nulle"); }
        if (!interv.isAnnulee()) {
            int restant = resteAPlanifier(interv.getUe(), interv.getType());
            if (interv.getDuree() > restant) {
                throw new IllegalArgumentException(
                    "Dépassement du service prévu pour l'UE " + interv.getUe()
                        + " en " + interv.getType()
                        + " (reste à planifier : " + restant + "h, demandé : " + interv.getDuree() + "h)"
                );
            }
        }
        interventionPlanifiees.add(interv);
    }


    public int resteAPlanifier(UE ue, TypeIntervention type) {
        int volumePrevu = 0;
        ServicePrevu sp = enseignements.get(ue);
        if (sp != null && type != null) {
            switch (type) {
                case CM -> volumePrevu = sp.getVolumeCM();
                case TD -> volumePrevu = sp.getVolumeTD();
                case TP -> volumePrevu = sp.getVolumeTP();
            }
        }

        int dejaPlanifie = 0;
        for (Intervention interv : interventionPlanifiees) {
            if (!interv.isAnnulee() && ue != null && ue.equals(interv.getUe()) && type == interv.getType()) {
                dejaPlanifie += interv.getDuree();
            }
        }
        return volumePrevu - dejaPlanifie;
    }
}
