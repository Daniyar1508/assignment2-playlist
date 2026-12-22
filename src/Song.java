public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays;
    private int likes;

    public Song(String title, Artist artist, int seconds) {
        this.title = (title == null || title.isBlank()) ? "Untitled" : title;
        this.artist = (artist == null) ? new Artist(null, null, 0) : artist;
        this.seconds = (seconds >= 1 && seconds <= 3600) ? seconds : 0;
        this.plays = 0;
        this.likes = 0;
    }

    public String getTitle() {
        return title;
    }

    // Artist never changes, so the object itself can be returned
    public Artist getArtist() {
        return artist;
    }

    public int getSeconds() {
        return seconds;
    }

    public int getPlays() {
        return plays;
    }

    public int getLikes() {
        return likes;
    }

    public void play() {
        plays++;
    }

    // at most one like per play
    public boolean like() {
        if (likes == plays) {
            return false;
        }
        likes++;
        return true;
    }

    public double likeRate() {
        if (plays == 0) {
            return 0.0;
        }
        return (double) likes / plays;
    }

    public String duration() {
        if (seconds == 0) {
            return "-:--";
        }
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    public String toString() {
        return title + " | " + artist.getName() + " | " + duration()
                + " | plays " + plays + " | likes " + likes;
    }
}
