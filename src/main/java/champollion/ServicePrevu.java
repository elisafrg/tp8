package champollion;

public class ServicePrevu {
    public final UE ue;
    public static  int volumeCM;
    public static int volumeTD;
    public static int volumeTP;

    public ServicePrevu(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        this.ue = ue;
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
    }

    public static  int getVolumeCM() {
        return volumeCM;
    }

    public static int getVolumeTD() {
        return volumeTD;
    }

    public static int getVolumeTP() {
        return volumeTP;
    }

    public void setVolumeCM(int v){
        this.volumeCM += v ;

    }
    public void setVolumeTD(int v){
        this.volumeTD += v ;

    }
    public void setVolumeTP(int v){
        this.volumeTP += v ;

    }


    public int heuresEquivalentTD() {
        double total = 1.5 * volumeCM + volumeTD + 0.75 * volumeTP;
        return (int) Math.round(total);
    }
}
