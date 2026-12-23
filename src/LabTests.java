public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases (3+)
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        check("Artist valid fields", a1.getName().equals("Aru Nova") && a1.getDebutYear() == 2018);
        check("Artist isActiveIn normal", a1.isActiveIn(2020) && !a1.isActiveIn(2015));

        Song s1 = new Song("Track 1", a1, 185);
        s1.play();
        boolean likedOnce = s1.like();
        boolean likedTwiceWithoutPlay = s1.like();
        check("Song play + like once + duration",
                s1.getPlays() == 1 && likedOnce && !likedTwiceWithoutPlay && s1.duration().equals("3:05"));
        check("Song likeRate double", Math.abs(s1.likeRate() - 1.0) < 1e-9);

        // Boundary cases (3+)
        Artist boundaryArtist = new Artist("Edge", "rock", 1900);
        check("Artist debutYear lower boundary 1900", boundaryArtist.getDebutYear() == 1900);

        Playlist smallPlaylist = new Playlist("Small", 0);
        Playlist largePlaylist = new Playlist("Large", 500);
        check("Playlist capacity clamped [1..100]",
                smallPlaylist.getCapacity() == 1 && largePlaylist.getCapacity() == 100);

        Song edgeSong = new Song("Edge", boundaryArtist, 3600);
        check("Song seconds upper boundary 3600", edgeSong.getSeconds() == 3600);

        // Invalid cases (3+)
        Artist badArtist = new Artist(null, "  ", 2099);
        check("Artist invalid defaults",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0
                        && !badArtist.isActiveIn(2026));

        Song badSong = new Song(" ", null, 0);
        check("Song invalid defaults & duration",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.duration().equals("-:--")
                        && badSong.likeRate() == 0.0);

        Playlist p = new Playlist("Test", 2);
        check("Playlist rejects null and duplicate (==)",
                p.add(s1) && !p.add(null) && !p.add(s1) && p.remove(-1) == null && !p.moveUp(0));

        // Copy check for getSongs()
        p.add(edgeSong);
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("Playlist getSongs() returns a copy", p.get(0) == s1 && p.getCount() == 2);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
