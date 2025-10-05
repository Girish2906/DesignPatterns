package BehaviouralPatterns.Iterator;


import java.lang.invoke.VolatileCallSite;
import java.util.ArrayList;
import java.util.List;

interface Playlist{
    PlaylistIterator createIterator() ;
}

class Video{
    private String title ;
    public Video(String title){
        this.title = title ;
    }
    public String getTitle(){
        return title ;
    }
}

interface PlaylistIterator{
    boolean hasNext() ;
    Video next() ;
}

class YoutubePlaylist implements  Playlist{
    private List<Video> videos = new ArrayList<>() ;
    public void addVideo(Video video){
        videos.add(video) ;
    }
    public PlaylistIterator createIterator(){
        return new YoutubePlaylistIterator(videos) ;
    }
}

class YoutubePlaylistIterator implements PlaylistIterator{
    private List<Video> videos ;
    private int position ;
    public YoutubePlaylistIterator(List<Video> videos){
        this.videos = videos ;
        this.position = 0 ;
    }
    public boolean hasNext(){
        return position < videos.size() ;
    }
    public Video next(){
        return hasNext() ? videos.get(position++)  : null;
    }
}

public class IteratorPattern {
    public static void main(String[] args) {
        YoutubePlaylist playlist = new YoutubePlaylist() ;
        playlist.addVideo(new Video("LLD Tutorial"));
        playlist.addVideo(new Video("System Design Basics"));
        PlaylistIterator iterator = playlist.createIterator() ;
        while(iterator.hasNext()){
            System.out.println(iterator.next().getTitle());
        }
    }
}
