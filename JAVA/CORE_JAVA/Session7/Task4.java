/*4.
Create a class called InstaProfile with instance variables username and followers 
and a method increaseFollowers(int count) that adds to followers and prints the updated count.
*/

class InstaProfile{
    String username;
    int followers;

    void increaseFollowers(int count){
        followers += count;
        System.out.println(followers);
    }

}

class Task4{
    public static void main(String[] args){
        InstaProfile ip = new InstaProfile();
        ip.username = "AJ BANNA";
        ip.increaseFollowers(54);
        ip.increaseFollowers(4);
        ip.increaseFollowers(93);

    }
}