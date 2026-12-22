public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        this.name = (name == null || name.isBlank()) ? "New playlist" : name;
        if (capacity < 1) {
            capacity = 1;
        } else if (capacity > 100) {
            capacity = 100;
        }
        this.songs = new Song[capacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return songs.length;
    }

    public boolean add(Song s) {
        if (s == null || count == songs.length) {
            return false;
        }
        // == compares objects, not titles: the same song object only once
        for (int i = 0; i < count; i++) {
            if (songs[i] == s) {
                return false;
            }
        }
        songs[count] = s;
        count++;
        return true;
    }

    public Song get(int index) {
        if (index >= 0 && index < count) {
            return songs[index];
        }
        return null;
    }

    public Song remove(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        Song removed = songs[index];
        for (int i = index; i < count - 1; i++) {
            songs[i] = songs[i + 1];
        }
        songs[count - 1] = null;
        count--;
        return removed;
    }

    public boolean moveUp(int index) {
        if (index < 1 || index > count - 1) {
            return false;
        }
        Song temp = songs[index - 1];
        songs[index - 1] = songs[index];
        songs[index] = temp;
        return true;
    }

    public void playAll() {
        for (int i = 0; i < count; i++) {
            songs[i].play();
        }
    }

    public int totalSeconds() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += songs[i].getSeconds();
        }
        return sum;
    }

    public Song mostPlayed() {
        Song best = null;
        for (int i = 0; i < count; i++) {
            // strict > keeps the first song on a tie
            if (best == null || songs[i].getPlays() > best.getPlays()) {
                best = songs[i];
            }
        }
        return best;
    }

    // a new array, so changing it does not change the playlist
    public Song[] getSongs() {
        Song[] copy = new Song[count];
        for (int i = 0; i < count; i++) {
            copy[i] = songs[i];
        }
        return copy;
    }

    public String toString() {
        int total = totalSeconds();
        return String.format("%s: %d/%d songs, total %d:%02d",
                name, count, songs.length, total / 60, total % 60);
    }

    public void printReport() {
        System.out.println(this);
        for (int i = 0; i < count; i++) {
            System.out.println("  " + (i + 1) + ". " + songs[i]);
        }
    }
}
