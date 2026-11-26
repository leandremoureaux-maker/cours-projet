package audio.model;

/**
 * Song
 */
public class Song {
    private String title;
    private String artist;
    private int duration;
    private String[] lyrics;

    /**
     * 
     * @param n_title
     * @param n_artist
     * @param n_duration
     */
    public Song(String title, String artist, int duration){
        try{
            if (title.equals("") || artist.equals("") || duration == 0){
            throw new IllegalArgumentException("\nl'artist ou le titre doivent être remplie ou une musique ne doit pas avoir un temps égale à 0.");
        }else{
            this.title = title;
            this.artist = artist;
            this.duration = duration;
            this.lyrics = new String[0];
        }
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
        
        
    }

    /**
     * 
     * @param n_title
     * @param n_artist
     * @param n_duration
     * @param n_lyrics
     */
    public Song(String title, String artist, int duration, String[] lyrics){
        try{
            if (title.equals("") || artist.equals("") || duration == 0 ){
                throw new IllegalArgumentException("\nl'artist ou le titre doivent être remplie ou une musique ne doit pas avoir un temps égale à 0.");
            }else if (lyrics.length == 0){
                throw new IllegalArgumentException("\nla chanson doit avoir des lyrics dans ce constructeur.");
            }else{
                this.title = title;
                this.artist = artist;
                this.duration = duration;
                this.lyrics = lyrics;
            }
        } catch (Exception e){
            System.err.println(e.getMessage());
        }
    }

    /**
     * 
     * @return
     */
    public String getTitle() {
        return this.title;
    }


    /**
     * 
     * @return
     */
    public String getArtist() {
        return this.artist;
    }
    
    /**
     * 
     * @return
     */
    public int getDuration() {
        return this.duration;
    }

    /**
     * 
     * @return
     */
    public String[] getLyrics() {
        return this.lyrics;
    }

    /**    
     * 
     * @return 
     */
    @Override
    public String toString() {
        String res = " titre : "+getTitle()+"\n durée : "+getDuration()+"\n artiste : "+getArtist()+"\n lyrics : "+getLyrics();
        return res;
    }
}

