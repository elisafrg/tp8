package champollion;

public class ServicePrevu {
    public  int volumeCM;
    public  int volumeTD;
    public  int volumeTP;

    public ServicePrevu( int volumeCM, int volumeTD, int volumeTP) {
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

    public  int getVolumeTP() {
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
