# Playlist

Keldibayev Daniyar, IT-2602. OOP (Java), Assignment 2.

## 1. What the program does

The program is the core of a music app with three classes. An `Artist` never changes after it is created. A `Song` belongs to one artist and counts how many times it was played and liked, with at most one like per play. A `Playlist` keeps songs in a fixed order in an array, and the same song object can be in several playlists at once. Every class checks its own data, so bad input is stored as an unknown value and never crashes the program.

![Class diagram](docs/classes.png)

`Song` → `Artist` is an association: one artist has many songs (1 to 0..*). `Playlist` → `Song` is an aggregation: a song lives without the playlist (0..* to 0..*).

## 2. How to compile and run

You need Java 17 or newer (I used Java 21). Run these commands in the project folder:

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Output of `Main` (invalid input, shared song, likes):

![Main start](docs/screenshots/main-start.png)

Output of `Main` (moveUp, remove, mostPlayed, copy from getSongs):

![Main end](docs/screenshots/main-end.png)

`LabTests`: all 41 checks pass:

![Tests start](docs/screenshots/tests-start.png)

![Tests end](docs/screenshots/tests-end.png)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**

`getArtist()` can return the object itself because an artist cannot be broken: all its fields are `final` and it has no setters. `getSongs()` must return a new array because an array can be changed: if it returned the real `songs` array, someone could write `null` into it and break the playlist.

**Why is the link between `Playlist` and `Song` an aggregation?**

If a playlist is deleted, the song does not disappear: it was created outside the playlist, and the playlist only keeps a link to it. The same song can also be in two playlists at once, like Steppe Wind in Gym and Chill.

**One bug I met and how I fixed it**

In `duration()` I wrote `"%d:%d"` instead of `"%d:%02d"`. `%d` prints the number as it is, without a leading zero, so 60 seconds became `1:0` instead of `1:00`, and three `duration` tests failed. I put `%02d` back, so the seconds always have two digits, and all tests passed again.

## 4. AI use

**I used ai for debuging and doing simple things.**
