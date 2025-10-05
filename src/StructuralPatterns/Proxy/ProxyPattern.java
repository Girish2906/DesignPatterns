package StructuralPatterns.Proxy;

import java.util.HashMap;
import java.util.Map;

interface VideoDownloader{
    String downloadVideo(String videoUrl) ;
}



class RealVideoDownloader implements VideoDownloader{
    public String downloadVideo(String videoUrl){
        System.out.println("Downloading video from the URL: " + videoUrl) ;
        return "Video content from: " + videoUrl ;
    }
}

class CachedVideoDownloader implements VideoDownloader{
    private RealVideoDownloader realDownloader ;
    private Map<String , String> cache ;
    public CachedVideoDownloader(){
        this.realDownloader = new RealVideoDownloader() ;
        this.cache = new HashMap<>() ;
    }
    public String downloadVideo(String url){
        if(cache.containsKey(url)){
            System.out.println("Returning cached video for: " + url);
            return cache.get(url) ;
        }
        System.out.println("Cache miss....Downloading");
        String video = realDownloader.downloadVideo(url) ;
        cache.put(url , video) ;
        return video ;
    }
}

public class ProxyPattern {

}