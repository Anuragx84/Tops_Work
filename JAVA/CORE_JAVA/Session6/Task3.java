/*3.
Imagine you are designing a Flipkart shopping cart. Create a CartItem class with attributes: itemName (String) and quantity (int). 
Write a method increaseQuantity() that adds 1 to the quantity and prints the updated value.
Hint: Call increaseQuantity() twice from main and observe the output.</em>
*/
class CartItem{
    String itemName;
    int quantity;
    void increaseQuantity(){
        quantity++;
        System.out.println("Quantity : " + quantity);
    }
}
class Task3{
    public static void main(String[] args){
        CartItem item = new CartItem();
        item.itemName = "Arjun";
        item.quantity = 1;
        item.increaseQuantity();
        item.increaseQuantity();
    }
}