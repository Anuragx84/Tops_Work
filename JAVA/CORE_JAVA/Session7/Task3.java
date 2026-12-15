/*3.
Write a class called FoodOrder with methods addItem(String itemName) and getOrderSummary() that 
keeps track of items added and displays the full order when called.
*/
class FoodOrder{
    int size, count = 0;
    String itemList[];

    FoodOrder(int size){
        this.size = size;
        itemList = new String[size];

    }

    void addItem(String itemName){
        if(count<size){
            itemList[count] = itemName;
            count++;
        }
        else{
            System.out.println("Order is full");
        }
    }

    void getOrderSummary(){
        for(int i=0;i<count;i++){
            System.out.println(itemList[i]);
        }
    }
}

class Task3{
    public static void main(String[] args){
        FoodOrder order = new FoodOrder(10);
        order.addItem("Pizza");
        order.addItem("Burger");
        order.addItem("Pasta");
        order.getOrderSummary();
    }
}