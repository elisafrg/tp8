package champollion;

public class ServicePrevu {
    public static  int volumeCM;
    public static int volumeTD;
    public static int volumeTP;

    public ServicePrevu( int volumeCM, int volumeTD, int volumeTP) {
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

    public void ajoutVolumeCM(int v){
        this.volumeCM += v ;

    }
    public void ajoutVolumeTD(int v){
        this.volumeTD += v ;

    }
    public void ajoutVolumeTP(int v){
        this.volumeTP += v ;

    }


    public int heuresEquivalentTD() {
        double total = 1.5 * volumeCM + volumeTD + 0.75 * volumeTP;
        return (int) Math.round(total);
    }
}
