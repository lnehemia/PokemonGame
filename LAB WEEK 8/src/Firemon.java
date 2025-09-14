import java.util.Random;

public class Firemon extends Jokemon {
    
    public Firemon(){
        super();
        type = "fire";
        special = new Random().nextInt(30,51);
    }

    public void levelUp (){
        level++;
        att += 3;
        maxhp += 1;
        hp += 1;
    }
}
