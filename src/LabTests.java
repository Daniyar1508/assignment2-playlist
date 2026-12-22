public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS  " + name); }
        else           { failed++; System.out.println("FAIL  " + name); }
    }

    public static void main(String[] args) {
        System.out.println("--- Normal cases ---");
        testNormal();
        System.out.println("--- Boundary cases ---");
        testBoundary();
        System.out.println("--- Invalid cases ---");
        testInvalid();

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }

    private static void testNormal() {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        check("artist keeps valid values", aru.getName().equals("Aru Nova")
                && aru.getGenre().equals("pop") && aru.getDebutYear() == 2018);
        check("artist toString with year",
                aru.toString().equals("Aru Nova (pop, since 2018)"));
        check("active after debut, not before", aru.isActiveIn(2020) && !aru.isActiveIn(2010));

        Song song = new Song("Hit", aru, 185);
        check("new song has 0 plays and 0 likes", song.getPlays() == 0 && song.getLikes() == 0);
        check("duration 185 -> 3:05", song.duration().equals("3:05"));
        song.play();
        song.play();
        check("like after a play works", song.like() && song.getLikes() == 1);
        check("likeRate is a double: 1 / 2 = 0.5", song.likeRate() == 0.5);

        Song a = new Song("A", aru, 100);
        Song b = new Song("B", aru, 200);
        Song c = new Song("C", aru, 300);
        Playlist list = new Playlist("Mix", 5);
        list.add(a);
        list.add(b);
        list.add(c);
        check("totalSeconds is the sum", list.totalSeconds() == 600);
        check("moveUp swaps with the previous song",
                list.moveUp(2) && list.get(1) == c && list.get(2) == b);
        check("remove shifts left without a gap", list.remove(0) == a && list.getCount() == 2
                && list.get(0) == c && list.get(1) == b && list.get(2) == null);

        b.play();
        check("mostPlayed finds the song with most plays", list.mostPlayed() == b);

        Playlist other = new Playlist("Other", 3);
        other.add(b);
        other.playAll();
        check("shared song: plays seen in both playlists",
                list.get(1).getPlays() == 2 && list.get(1) == other.get(0));

        Song[] copy = list.getSongs();
        check("getSongs has length count", copy.length == 2 && copy[0] == c);
        copy[0] = null;
        check("getSongs returns a copy", list.get(0) == c && list.getCount() == 2);
    }

    private static void testBoundary() {
        check("debut years 1900 and 2026 are kept",
                new Artist("A", "pop", 1900).getDebutYear() == 1900
                        && new Artist("A", "pop", 2026).getDebutYear() == 2026);
        Artist aru = new Artist("Aru", "pop", 2018);
        check("active in the debut year itself", aru.isActiveIn(2018));
        check("seconds 1 and 3600 are kept",
                new Song("S", aru, 1).getSeconds() == 1
                        && new Song("S", aru, 3600).getSeconds() == 3600);
        check("duration 60 -> 1:00", new Song("S", aru, 60).duration().equals("1:00"));
        check("duration 3600 -> 60:00", new Song("S", aru, 3600).duration().equals("60:00"));

        Song song = new Song("S", aru, 100);
        check("no like without a play", !song.like() && song.getLikes() == 0);
        check("likeRate with no plays is 0.0", song.likeRate() == 0.0);
        song.play();
        song.like();
        check("second like after one play is refused", !song.like() && song.getLikes() == 1);

        check("capacity 0 -> 1, 101 -> 100", new Playlist("P", 0).getCapacity() == 1
                && new Playlist("P", 101).getCapacity() == 100);
        Playlist one = new Playlist("One", 1);
        one.add(song);
        check("full playlist refuses a song", !one.add(new Song("X", aru, 10)) && one.getCount() == 1);
        check("moveUp(0) is refused", !one.moveUp(0));
        check("remove the last song leaves an empty list", one.remove(0) == song
                && one.getCount() == 0 && one.get(0) == null);

        Playlist tie = new Playlist("Tie", 3);
        Song first = new Song("First", aru, 10);
        Song second = new Song("Second", aru, 10);
        tie.add(first);
        tie.add(second);
        check("mostPlayed returns the first on a tie", tie.mostPlayed() == first);
        check("empty playlist: mostPlayed null, total 0, empty copy",
                one.mostPlayed() == null && one.totalSeconds() == 0 && one.getSongs().length == 0);
    }

    private static void testInvalid() {
        Artist bad = new Artist("   ", null, 1850);
        check("bad artist -> Unknown artist, other, 0", bad.getName().equals("Unknown artist")
                && bad.getGenre().equals("other") && bad.getDebutYear() == 0);
        check("year 2027 -> 0", new Artist("A", "pop", 2027).getDebutYear() == 0);
        check("unknown year: never active, short toString",
                !bad.isActiveIn(2026) && bad.toString().equals("Unknown artist (other)"));

        Song song = new Song(null, null, 0);
        check("bad song -> Untitled, unknown artist, 0 seconds",
                song.getTitle().equals("Untitled")
                        && song.getArtist().getName().equals("Unknown artist")
                        && song.getSeconds() == 0);
        check("seconds 3601 -> 0", new Song("S", bad, 3601).getSeconds() == 0);
        check("unknown length -> -:--", song.duration().equals("-:--"));

        Playlist list = new Playlist(" ", 3);
        check("blank playlist name -> New playlist", list.getName().equals("New playlist"));
        check("add(null) is refused", !list.add(null) && list.getCount() == 0);
        list.add(song);
        check("the same song object twice is refused", !list.add(song) && list.getCount() == 1);
        check("a different song with the same title is accepted",
                list.add(new Song(null, null, 0)) && list.getCount() == 2);
        check("get with a bad index returns null", list.get(-1) == null && list.get(2) == null);
        check("remove with a bad index returns null",
                list.remove(-1) == null && list.remove(5) == null && list.getCount() == 2);
        check("moveUp with a bad index is refused", !list.moveUp(2) && !list.moveUp(-1));
    }
}
