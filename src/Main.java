import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int [] sides = {1,2,3,4,5,6};
        Die die=new Die(sides);
        System.out.println(" Enter the player 1 name : ");
        Player p1=new Player(s.nextLine());
        System.out.println(" Enter the player 2 name : ");
        Player p2=new Player(s.nextLine());
        Dicegame game =new Dicegame(p1,p2,die);
        System.out.println("Starting game ...........");
        for(int i=1;i<=3;i++){
            System.out.println("Round "+i);
            game.playground();
        }
        game.showFinalWinner();
    }
}