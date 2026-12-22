public class Main {
    public static void main(String[] args) {
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist kairat = new Artist("Kairat Beats", "hip-hop", 2012);
        System.out.println("Artists: " + aru + ", " + kairat);

        Artist badArtist = new Artist("  ", null, 1850);
        Song badSong = new Song(null, null, -5);
        System.out.println("Invalid artist -> " + badArtist);
        System.out.println("Invalid song   -> " + badSong);
        System.out.println();

        // two songs by the same artist object
        Song daniyar = new Song("Daniyar", aru, 185);
        Song night = new Song("Night Drive", aru, 214);
        Song steppe = new Song("Steppe Wind", kairat, 247);
        Song city = new Song("City Lights", kairat, 198);
        System.out.println("Same artist object: " + (daniyar.getArtist() == night.getArtist()));
        System.out.println();

        Playlist gym = new Playlist("Gym", 5);
        gym.add(daniyar);
        gym.add(steppe);
        gym.add(city);

        Playlist chill = new Playlist("Chill", 4);
        chill.add(night);
        chill.add(steppe);   // the shared song
        chill.add(daniyar);

        System.out.println("Add the same song twice: " + gym.add(steppe));
        System.out.println();

        gym.playAll();
        gym.playAll();
        gym.playAll();
        chill.playAll();

        steppe.like();
        steppe.like();
        daniyar.like();
        System.out.println("Like Night Drive twice after 1 play: "
                + night.like() + ", " + night.like());
        System.out.println();

        gym.printReport();
        chill.printReport();
        System.out.println();

        System.out.println("Shared song: Gym " + gym.get(1).getPlays()
                + " plays, Chill " + chill.get(1).getPlays() + " plays, same object: "
                + (gym.get(1) == chill.get(1)));
        System.out.printf("Steppe Wind like rate: %.2f%n", steppe.likeRate());
        System.out.println();

        System.out.println("moveUp(2) in Gym: " + gym.moveUp(2));
        System.out.println("moveUp(0) in Gym: " + gym.moveUp(0));
        gym.printReport();
        System.out.println("Removed from Gym: " + gym.remove(0));
        System.out.println("remove(10) in Gym: " + gym.remove(10));
        gym.printReport();
        System.out.println("Most played in Chill: " + chill.mostPlayed());
        System.out.println();

        Song[] copy = chill.getSongs();
        copy[0] = null;
        System.out.println("After copy[0] = null, Chill still starts with: " + chill.get(0));
        System.out.println("Chill count is still " + chill.getCount());
    }
}
