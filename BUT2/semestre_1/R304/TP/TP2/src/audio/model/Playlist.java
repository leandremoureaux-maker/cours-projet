package audio.model;
import java.util.ArrayList;
/**
 * Playlist
 */
public class Playlist {
    private int currentSongs;
    private ArrayList<Song> songs;

    /**
     * 
     */
    public Playlist(){
        currentSongs = 0;
    }

    /**
     * 
     * @param song
     */
    public void addSong(Song song){
        songs.add(song);
    }

    /**
     * 
     * @return
     */
    public int getCurrentSongs() {
        return this.currentSongs;
    }

    /**
     * 
     */
    public void nextSong(){
        int nextSong = this.currentSongs+1;
        if ( nextSong > songs.size()){
            this.currentSongs = nextSong%songs.size();
        }else{
            this.currentSongs++;
        }
    }

    /**
     * 
     * @return
     */
    public boolean isEmpty(){
        return songs.isEmpty();
    }
    
}
