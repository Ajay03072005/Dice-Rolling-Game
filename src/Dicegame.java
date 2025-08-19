import java.sql.SQLOutput;
import java.util.*;
public class Dicegame {
    private Player player1;
    private Player player2;
    private Die die;
    private int win1;
    private int win2;
    public Dicegame(Player p1,Player p2 , Die die) {
        this.player1 = p1;
        this.player2 = p2;
        this.die=die;
    }
    public void playground(){
        int roll1= die.roll();
        int roll2 = die.roll();
        System.out.println(player1.getName() + " rolled: " + roll1);
        System.out.println(player2.getName() + " rolled: " + roll2);
        if(roll1>roll2){
            System.out.println("Player 1 is the winner");
            win1++;

        }
        else if(roll2>roll1){
            System.out.println("Player 2 is the winner");
            win2++;
        }
        else{
            System.out.println("Match  draw");
        }
    }
    public void showFinalWinner() {
        System.out.println("Final Scores:");
        System.out.println(player1.getName() + ": " + player1.getScore());
        System.out.println(player2.getName() + ": " + player2.getScore());

        if (win1>win2) {
            System.out.println("🏆 " + player1.getName() + " is the Overall Winner!");
        } else if (win2> win1) {
            System.out.println("🏆 " + player2.getName() + " is the Overall Winner!");
        } else {
            System.out.println("🤝 It's a Draw!");
        }
    }


}
