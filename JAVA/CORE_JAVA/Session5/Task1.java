/*1. 
Declare and initialize a String array called recentSearches to store the last 10 search terms 
a user entered in a Flipkart-style app, then print each term using a for loop.
*/
public class Task1 {
    public static void main(String[] args){
        String[] recentSearches = {
            "iPhone 16",
            "Samsung Galaxy S25",
            "HP Laptop",
            "Wireless Earbuds",
            "Smart Watch",
            "Nike Shoes",
            "Bluetooth Speaker",
            "Gaming Mouse",
            "Mechanical Keyboard",
            "Power Bank"
        };

        for(int i=0;i<recentSearches.length;i++){
            System.out.println(recentSearches[i]);
        }
    }
}
