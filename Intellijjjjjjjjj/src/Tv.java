class SampleTV {
    private int channel;
    private int volumelevel;
    boolean on = false;

    SampleTV(){
        System.out.println("Constructor called ");
    }
    // now implementing method of this class
    public void turnOn(){
        on = true;
    }
    public void turnOff(){
        on = false;
    }
    public void setChannel(int channelNo){
        channel = channelNo;
    }
    public void setVolume(int volumeset){
        volumelevel = volumeset;
    }
    public void channelUp(){
        if(on && channel < 120){
            channel++;
        }
    }
    public void channelDown(){
        if(on && channel > 1){
            channel--;
        }
    }
    public void volumeUp(){
        if(on && channel < 10){
            volumelevel++;
        }
    }
    public void volumeDown(){
        if(on && channel > 1){
            volumelevel--;
        }
    }
}
public class Tv{
    public static void main(String[] args) {
        SampleTV tv = new SampleTV();
        
    }
}