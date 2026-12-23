public class Main {
    public static void main(String[] args) {

        Artist aruNova = new Artist("Aru Nova", "pop", 2018);
        Artist synthEcho = new Artist("Synth Echo", "electronic", 2021);


        Artist invalidArtist = new Artist("   ", "", 1800);
        System.out.println("Invalid artist: " + invalidArtist);

        Song s1 = new Song("Night Lights", aruNova, 185);
        Song s2 = new Song("Dilyara's Echo", aruNova, 214);
        Song s3 = new Song("Glass Horizon", synthEcho, 242);
        Song s4 = new Song("Midnight Pulse", synthEcho, 198);

        Song invalidSong = new Song("", null, -5);
        System.out.println("Invalid song: " + invalidSong);
        System.out.println();

        Playlist morning = new Playlist("Morning Run", 10);
        Playlist favorites = new Playlist("Favorites", 10);

        morning.add(s1);
        morning.add(s2);
        morning.add(s3);

        favorites.add(s2);
        favorites.add(s4);

        morning.playAll();
        morning.playAll();
        morning.playAll();
        favorites.playAll();

        s2.like();
        s2.like();
        s1.like();

        morning.printReport();
        System.out.println();
        favorites.printReport();
        System.out.println();

        Song sharedInMorning = morning.get(1);
        Song sharedInFavorites = favorites.get(0);
        System.out.println("Shared song plays in morning: " + sharedInMorning.getPlays()
                + ", in favorites: " + sharedInFavorites.getPlays());

        System.out.println("moveUp(1) in morning: " + morning.moveUp(1));
        Song removed = morning.remove(2);
        System.out.println("Removed from morning: " + removed);
        System.out.println("Most played in morning: " + morning.mostPlayed());
        System.out.println();

        Song[] snapshot = morning.getSongs();
        int countBefore = morning.getCount();
        snapshot[0] = null;
        System.out.println("After mutating snapshot[0] = null:");
        System.out.println("Playlist count unchanged: " + morning.getCount() + " (was " + countBefore + ")");
        System.out.println("Playlist first song still intact: " + morning.get(0));
    }
}
