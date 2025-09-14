import java.util.Random;

public abstract class Jokemon {
    Random r = new Random();
    protected String name, type;
    protected boolean isWet, isBurn;
    protected int rarity, att, hp, maxhp, level, exp, shield, special;
    protected Equipment equippedEquipment;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getSpecial() {
        return special;
    }

    public void setSpecial(int special) {
        this.special = special;
    }

    public int getShield() {
        return shield;
    }
    public void setShield(int shield) {
        this.shield = shield;
    }

    public boolean isWet() {
        return isWet;
    }

    public void setWet(boolean isWet) {
        this.isWet = isWet;
    }

    public boolean isBurn() {
        return isBurn;
    }

    public void setBurn(boolean isBurn) {
        this.isBurn = isBurn;
    }

    public int getRarity() {
        return rarity;
    }

    public void setRarity(int rarity) {
        this.rarity = rarity;
    }

    public int getAtt() {
        return att;
    }

    public void setAtt(int att) {
        this.att = att;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getMaxhp() {
        return maxhp;
    }

    public void setMaxhp(int maxhp) {
        this.maxhp = maxhp;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getExp() {
        return exp;
    }

    public void setExp(int exp) {
        this.exp = exp;
    }

    public Equipment getEquippedEquipment() {
        return equippedEquipment;
    }

    public void setEquippedEquipment(Equipment equippedEquipment) {
        this.equippedEquipment = equippedEquipment;
    }

    public Jokemon(){
        name = "defaultJokemon";
        isBurn = false;
        isWet = false;
        exp = 0;
        level = 1;
        rarity = r.nextInt(1, 11);
        att = r.nextInt(3, 8);
        maxhp = r.nextInt(30, 56);
        hp = maxhp;
        type = "";
    }
}
