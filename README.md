# Assignment 2: Playlist

**Author:** Dilyara Sailaubay (SE-2628)

1. What the Program Does & Class Diagram
This project implements the core logic of a music app in Java using encapsulation and fixed-size arrays without exceptions. The `Artist` class stores immutable artist details with safe fallback values for invalid inputs, while `Song` tracks playback counts, likes (at most one like per play), and formatted duration. The `Playlist` class manages an ordered array of song references and supports adding without duplicates, removing without gaps, moving songs up, playing all songs, and returning a safe copy of the song list. The UML diagram below shows the association between `Song` and `Artist` and the aggregation between `Playlist` and `Song`.


2. How to Compile, Run & Screenshots
```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
Main output screenshot: "C:\Users\user\Pictures\Screenshots\Снимок экрана 2026-12-23 180958.png"
LabTests output screenshot: "C:\Users\user\Pictures\Screenshots\Снимок экрана 2026-12-23 181039.png"

3. Design Questions & Bug Fix

Why may getArtist() return the object itself, while getSongs() must return a new array?
An Artist object cannot be changed after creation because all its fields are final and there are no setters, so returning the reference directly is safe. In contrast, Java arrays are mutable: if getSongs() returned the internal songs array, external code could overwrite elements with null, swap items, or break the playlist's count invariant.
Why is the link between Playlist and Song an aggregation?
A Song exists independently of any Playlist and can be shared across multiple playlists at the same time. Removing a song from a playlist or deleting the playlist does not destroy the Song object.
One bug I met and how I fixed it:
In remove(int index), shifting elements to the left left a duplicate reference to the last song in the freed slot at the end of the active range. I fixed this by decrementing count and explicitly setting songs[count] = null.

4. AI Use
AI assistant (Gemini) was used to draft initial code examples and structure this README template. AI code completion in the IDE was turned off. All submitted code was reviewed and checked manually.
