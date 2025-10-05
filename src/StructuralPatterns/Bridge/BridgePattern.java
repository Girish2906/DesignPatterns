package StructuralPatterns.Bridge;
interface VideoQuality{
    void load(String title) ;
}

class SDQuality implements VideoQuality{
    public void load(String title){
        System.out.println("Streaming " + title + " in SQ quality" );
    }
}

class HDQuality implements VideoQuality{
    public void load(String title){
        System.out.println("Streaming " + title + " in HD quality" );
    }
}
class UltraHDQuality implements VideoQuality{
    public void load(String title){
        System.out.println("Streaming " + title + " in UltraHD quality" );
    }
}

class K8Player implements VideoQuality{
    public void load(String title){
        System.out.println("Streaming " + title + " in 8K quality" );
    }
}


abstract class VideoPlayer{
    protected VideoQuality quality;
    public VideoPlayer(VideoQuality quality){
        this.quality = quality ;
    }
    public abstract void play(String title) ;
}

class WebPlayer extends VideoPlayer{

    public WebPlayer(VideoQuality quality) {
        super(quality);
    }

    public void play(String title){
        System.out.println("Web Platform");
        quality.load(title) ;
    }
}

class MobilePlayer extends VideoPlayer{
    public MobilePlayer(VideoQuality videoQuality){
        super(videoQuality) ;
    }
    public void play(String title){
        System.out.println("Mobile Platform");
        quality.load(title) ;
    }
}



public class BridgePattern {
    public static void main(String[] args) {
        VideoPlayer videoPlayer = new WebPlayer(new HDQuality()) ;
        videoPlayer.play("title");
        VideoPlayer videoPlayer2 = new MobilePlayer(new K8Player()) ;
    }
}
