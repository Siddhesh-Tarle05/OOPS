package OOP_Practice.Q14_Interface;
interface Camera{
    void takePhoto();
} 
interface MusicPlayer{
    void playMusic();
}
class SmartPhone implements Camera,MusicPlayer{
    @Override
    public void takePhoto(){
        System.out.println("taking a photo");
    }
    @Override
    public void playMusic(){
        System.out.println("playing Music");
    }
}
public class Main {
    public static void main(String[] args) {
        SmartPhone s = new SmartPhone();
        s.playMusic();
        s.takePhoto();
        Camera c = new SmartPhone();
        c.takePhoto();
        // c.playMusic()   not possible 
    }
}
