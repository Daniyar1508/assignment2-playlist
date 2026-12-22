public class Artist {
    private final String name;
    private final String genre;
    private final int debutYear;

    public Artist(String name, String genre, int debutYear) {
        this.name = isBlank(name) ? "Unknown artist" : name;
        this.genre = isBlank(genre) ? "other" : genre;
        this.debutYear = (debutYear >= 1900 && debutYear <= 2026) ? debutYear : 0;
    }

    private static boolean isBlank(String text) {
        return text == null || text.isBlank();
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getDebutYear() {
        return debutYear;
    }

    // 0 means the debut year is unknown
    public boolean isActiveIn(int year) {
        return debutYear != 0 && year >= debutYear;
    }

    public String toString() {
        if (debutYear == 0) {
            return name + " (" + genre + ")";
        }
        return name + " (" + genre + ", since " + debutYear + ")";
    }
}
