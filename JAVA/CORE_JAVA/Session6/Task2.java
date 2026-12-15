/*2.
Build a Java class called Playlist that represents a Spotify playlist with attributes: playlistName (String) 
and totalSongs (int). Add a method displayInfo() that prints both attributes in a user-friendly format.
*/
class Playlist{
    String playlistName;
    int totalSongs;
    void displayInfo(){
        System.out.println(playlistName + " " + totalSongs);
    }
}
class Task2{
    public static void main(String[] args){
        Playlist p = new Playlist();
        p.playlistName = "My Favorites";
        p.totalSongs = 25;
        p.displayInfo();
    }
}