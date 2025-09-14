import java.util.Random;

public class Grassmon extends Jokemon{

    public Grassmon(){
        super();
        shield = 0;
        type = "grass";
        special = new Random().nextInt(3,11);
    }

    public void levelUp (){
        level++;
        att += 1;
        maxhp += 3;
        hp += 3;
    }
}
