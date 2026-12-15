class MovieTicket{
    double price;
    static int totalTickets;
    void bookTicket(int amount){
        totalTickets++;
    }
    void checkTotalTickets(){
        System.out.println("Total number of ticket : " + totalTickets);
    }

}

public class Task2 {
    public static void main(String[] args){
        MovieTicket m1 = new MovieTicket();
        MovieTicket m2 = new MovieTicket();
        m1.price = 250;
        m2.price = 350;

        m1.bookTicket(2);
        m2.bookTicket(3);

        m1.checkTotalTickets();
    }    
}
