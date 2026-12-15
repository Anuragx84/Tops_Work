/*2.
Create a 2D integer array called matchScores to represent the runs scored by 5 IPL teams in their last 3 matches. 
Fill it with sample values and display the scores in a table format using nested loops.Hint: Use matchScores[team][match] to access each score.
*/

class Task2{
    public static void main(String[] args){
        int matchScores[][] = {
            {180, 195, 165},
            {210, 175, 190},
            {160, 185, 200},
            {190, 220, 175},
            {175, 180, 205}
        };
        for(int i=0;i<matchScores.length;i++){
            System.out.println();
            System.out.print("Team " + (i+1));
            for(int j=0;j<matchScores[i].length;j++){
                System.out.print("    " + matchScores[i][j]);
            }
        }

    }
}