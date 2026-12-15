/*1.
Create a Java class named Product with two attributes: productName (String) and price (double). 
Create an object of Product in your main method and print its details.
 */

class Product{
    String productName;
    double price;    
}

class Task1{
    public static void main(String[] args){
        Product p1 = new Product();
        p1.price = 5000;
        p1.productName = "Shoes";

        System.out.println("Product : " + p1.productName + "   price : " + p1.price);
    }
}