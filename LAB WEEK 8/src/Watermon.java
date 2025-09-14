import java.util.Random;

public class Watermon extends Jokemon {
    
    public Watermon() {
        super();
        type = "water";
        special = new Random().nextInt(40,61);
    }

    public void levelUp (){
        level++;
        att += 2;
        maxhp += 2;
        hp += 2;
    }
}
