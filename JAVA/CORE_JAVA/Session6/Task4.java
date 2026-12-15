/*4.
Create a Java class called MovieTicket for a BookMyShow-style app, with attributes: movieTitle (String) and seatNumber (String). 
Add a constructor to initialize both attributes and a method printTicket() to display the ticket details.
*/

class MovieTicket{
    String movieTitle;
    String seatNumber;

    MovieTicket(String movieTitle,String seatNumber){
        this.movieTitle = movieTitle;
        this.seatNumber = seatNumber;
    }

    void printTicket(){
        System.out.println("MovieTitle = " + movieTitle + " SeatNumber = " + seatNumber);
    }

}

class Task4{
    public static void main(String[] args){
        MovieTicket m = new MovieTicket("Ashqui","57");
        m.printTicket();
    }
}