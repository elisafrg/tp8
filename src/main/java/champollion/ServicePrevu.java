package champollion;

public class ServicePrevu {
    public final UE ue;
    public final int volumeCM;
    public final int volumeTD;
    public final int volumeTP;

    public ServicePrevu(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        this.ue = ue;
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
    }

    public int getVolumeCM() {
        return volumeCM;
    }

    public int getVolumeTD() {
        return volumeTD;
    }

    public int getVolumeTP() {
        return volumeTP;
    }

    public int heuresEquivalentTD() {
        double total = 1.5 * volumeCM + volumeTD + 0.75 * volumeTP;
        return (int) Math.round(total);
    }
}
