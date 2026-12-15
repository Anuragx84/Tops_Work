/*1.
Create a Java class named Playlist with a method addSong() that prints 'Song added to playlist' and 
another method checkSongCount() that prints the total number of songs added.
*/
class Playlist{
    int count = 0;
    void addSong(){
        System.out.println("Song added to playlist");
        count++;
    }

    void checkSongCount(){
        System.out.println("Total number of songs : " + count);
    }
}
public class Task1{
    public static void main(String[] args){
        Playlist p = new Playlist();
        p.addSong();
        p.addSong();
        p.checkSongCount();
    }
}
