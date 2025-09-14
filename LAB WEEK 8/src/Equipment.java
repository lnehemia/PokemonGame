public abstract class Equipment implements Object {
    protected String type, equippedBy;
    protected boolean equipped = false;
    protected int level;

    public String getEquippedBy() {
        return equippedBy;
    }

    public void setEquippedBy(String equippedBy) {
        this.equippedBy = equippedBy;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getStats(){
        return level*2;
    }

    @Override
    public void equip() {
        equipped = true;
    };
}
