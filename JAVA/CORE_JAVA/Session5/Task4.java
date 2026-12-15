/*4.
Simulate a BookMyShow movie seat layout using a 2D char array (5 rows, 6 columns) where 'A' means available and 'B' means booked. 
Write code to count and print the number of available seats.Constraint: Do not use any external libraries or ArrayList.
*/

class Task4{
    public static void main(String[] args){
        char seats[][] = {
            {'A', 'B', 'A', 'A', 'B', 'A'},
            {'B', 'A', 'A', 'B', 'A', 'A'},
            {'A', 'A', 'B', 'A', 'B', 'A'},
            {'B', 'B', 'A', 'A', 'A', 'B'},
            {'A', 'B', 'A', 'B', 'A', 'A'}
        };
        int countseats = 0;
        for(int i=0;i<seats.length;i++){
            for(int j=0;j<seats[i].length;j++){
                if(seats[i][j]=='A'){
                    countseats++;
                }
            }
        }
        System.out.println("Total available seats : " + countseats);
    }
}