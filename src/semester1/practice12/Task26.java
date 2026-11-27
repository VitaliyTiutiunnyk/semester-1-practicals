package semester1.practice12;

import java.util.Objects;
import java.util.*;

public class Task26 {
    public static void run(){
        Playlist playlist = new Playlist();
        playlist.addSong(new Song("Numb", "Linkin Park", 185));
        playlist.addSong(new Song("Believer", "Imagine Dragons", 204));
        playlist.addSong(new Song("The Nights", "Avicii", 176));
        playlist.addSong(new Song("Enemy", "Imagine Dragons", 173));
        playlist.addSong(new Song("Numb", "Linkin Park", 185));

        System.out.println("Tracks: " + playlist.getTracksCopy().size());
        System.out.println("Total duration: " + playlist.getTotalDuration());
    }
}
final class Song{
    private final String title;
    private final String artist;
    private final int durationSec;
    Song(String title, String  artist, int durationSec){
        this.title=title;
        this.artist=artist;
        this.durationSec=durationSec;
    }

    public int getDurationSec() {
        return durationSec;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, artist);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Song song = (Song) obj;

        return Objects.equals(title, song.title)
                && Objects.equals(artist, song.artist);
    }
}
class  Playlist implements Iterable<Song> {
    private final Set<Song> tracks = new LinkedHashSet<>();
    public void addSong(Song song) {
        tracks.add(song);
    }
    public Set<Song> getTracksCopy() {
        Set<Song> copyTracks = new LinkedHashSet<>(tracks);
        return copyTracks;

    }

    @Override
    public Iterator<Song> iterator() {
        return getTracksCopy().iterator();
    }
    public int getTotalDuration() {
        int total = 0;

        for (Song s : this) {
            total += s.getDurationSec();
        }
        return total;
    }
}
