import java.util.*;
public class Die {

    private int []sides;
    private Random random;
    public Die (int [] sides){
        this.sides =sides;
        this.random= new Random();
    }
    public int roll(){
        int index= random.nextInt(sides.length);
        return sides[index];
    }
}
