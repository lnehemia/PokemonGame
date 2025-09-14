import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Logic {
    Scanner s = new Scanner(System.in);
    Random r = new Random();
    ArrayList<Equipment> ListEquipment = new ArrayList<>();
    ArrayList<GrapeSoda> ListGrapeSoda = new ArrayList<>();
    ArrayList<Item> ListJokeball = new ArrayList<>();
    ArrayList<Jokemon> ListJokemon = new ArrayList<>();
    ArrayList<Jokemon> Party = new ArrayList<>();
    Trainer T = new Trainer();

    public void enterGame() {
        System.out.print("Enter player name: ");
        String playername = s.next() + s.nextLine();
        T.setName(playername);
        chooseStarter();
    }

    public void chooseStarter() {
        System.out.println("Choose your starter Jokemon\n" + "1. Fire\n" + "2.Water\n" + "3.Grass\n");
        System.out.print("Enter: ");
        int chosen = s.nextInt();
        switch (chosen) {
            case 1:
                Firemon firemon = new Firemon();
                Party.add(firemon);
                break;

            case 2:
                Watermon watermon = new Watermon();
                Party.add(watermon);
                break;

            case 3:
                Grassmon grassmon = new Grassmon();
                Party.add(grassmon);
                break;

            default:
                break;
        }
        showMainMenu();
    }

    public void showMainMenu() {
        System.out.println(
                "MAIN MENU\n" +
                        "=== JOKEMON ===\n" +
                        "1. View Jokemons\n" +
                        "2. Set Jokemon Party\n" +
                        "3. View Equipments\n" +
                        "4. Wild Battle\n" +
                        "5. Trainer Battle\n" +
                        "6. EXIT\n" +
                        "================\n");
        System.out.print("Enter: ");
        int chosen = s.nextInt();
        switch (chosen) {
            case 1:
                viewJokemon();
                break;

            case 2:
                setParty();
                break;

            case 3:
                viewEquipment();
                break;

            case 4:
                averageCounter();
                break;

            case 5:
                averageCounter2();
                break;

            case 6:
                System.out.println("Thank you for playing!");
                System.exit(0);
                break;

            default:
                break;
        }
    }

    public void viewJokemon() {
        if (ListJokemon.size() == 0) {
            System.out.println("You don't have any Jokemon");
            showMainMenu();
        } else {
            System.out.println("=== VIEW JOKEMONS ===");
            for (int i = 0; i < ListJokemon.size(); i++) {
                System.out.println((i + 1) + ". " + ListJokemon.get(i).getName()
                        + " | HP " + ListJokemon.get(i).getMaxhp()
                        + "/" + ListJokemon.get(i).getHp()
                        + " | Lv. " + ListJokemon.get(i).getLevel()
                        + " [" + ListJokemon.get(i).getType() + "]");
            }
            System.out.println("0. Exit List");
            System.out.println("================");
            System.out.print("Input: ");
            int input = s.nextInt();
            if (input == 0) {
                showMainMenu();
            } else {
                if (input > ListJokemon.size()) {
                    System.out.println("Unidentified index");
                    viewJokemon();
                } else {
                    int index = input - 1;
                    viewJokemon2(index);
                }
            }

        }
    }

    public void viewJokemon2(int index) {
        int detailsChoice;
        Jokemon jkm = ListJokemon.get(index);

        while (true) {
            System.out.println("=== " + jkm.getName() + "'s STATS ===");
            System.out.println("Lv. " + jkm.getLevel());
            System.out.println("HP: " + jkm.getHp() + "/" + jkm.getMaxhp());
            System.out.println("ATK: " + jkm.getAtt());
            System.out.println("Rarity: " + jkm.getRarity());
            if (jkm.getType().equalsIgnoreCase("fire")) {
                System.out.println("Blaze: " + jkm.getSpecial());
            } else if (jkm.getType().equalsIgnoreCase("water")) {
                System.out.println("Torrent: " + jkm.getSpecial());
            } else if (jkm.getType().equalsIgnoreCase("grass")) {
                System.out.println("Bloom: " + jkm.getSpecial());
            }

            if (jkm.getEquippedEquipment() == null) {
                System.out.println("Equip: None");
            } else if (jkm.getEquippedEquipment().getType().equalsIgnoreCase("training scarf")) {
                System.out.println("Equip: Training Scarf Lv. 1");
            } else if (jkm.getEquippedEquipment().getType().equalsIgnoreCase("chestplate")) {
                System.out.println("Equip: Chestplate Lv. " + jkm.getEquippedEquipment().getLevel() + " | +"
                        + jkm.getEquippedEquipment().getStats() + " HP");
            } else if (jkm.getEquippedEquipment().getType().equalsIgnoreCase("sword")) {
                System.out.println("Equip: Sword Lv. " + jkm.getEquippedEquipment().getLevel() + " | +"
                        + jkm.getEquippedEquipment().getStats() + " ATK");
            } else if (jkm.getEquippedEquipment().getType().equalsIgnoreCase("elemental orb")) {
                System.out.println("Equip: Elemental Orb Lv. " + jkm.getEquippedEquipment().getLevel() + " | +"
                        + jkm.getEquippedEquipment().getStats() + " SPECIAL");
            }

            System.out.println("================");
            System.out.println("1. Rename Jokemon");
            System.out.println("2. Manage Equipment");
            System.out.println("0. Return to Jokemon Selection");
            System.out.print("Input: ");
            detailsChoice = s.nextInt();
            if (detailsChoice == 0) {
                System.out.println("Returning to Jokemon Selection");
                viewJokemon();
            } else if (detailsChoice == 1) {
                System.out.println("Your jokemon's name before: " + jkm.getName());
                System.out.print("Your jokemon's new name: ");
                String temp = s.next() + s.nextLine();
                jkm.setName(temp);
                System.out.println("Your jokemon has been renamed to " + jkm.getName());
                showMainMenu();
                break;
            } else if (detailsChoice == 2) {
                manageEquipment(jkm);
                break;
            } else {
                System.out.println("Invalid Choice");
            }
        }
    }

    public void manageEquipment(Jokemon jkm) {
        int selectEquip;
        while (true) {
            System.out.println("=== " + jkm.getName() + "'s EQUIPMENT ===");
            if (jkm.getEquippedEquipment() == null) {
                System.out.println("Current Equipment: NONE");
            } else {
                System.out.println("Current Equipment: " + jkm.getEquippedEquipment().getType());
            }
            viewEquipment();
            System.out.println("0. Exit");
            System.out.print("Select Equipment: ");
            selectEquip = s.nextInt();
            if (selectEquip == 0) {
                showMainMenu();
                break;
            } else if (selectEquip < 0 || selectEquip > ListEquipment.size()) {
                System.out.println("Invalid Choice");
            } else {
                ListEquipment.add(jkm.getEquippedEquipment());
                jkm.setEquippedEquipment(ListEquipment.get(selectEquip - 1));
                ListEquipment.remove(selectEquip);
                showMainMenu();
                break;
            }
        }
    }

    public void setParty() {
        System.out.println("=== JOKEMON PARTY ===");
        for (int i = 0; i < Party.size(); i++) {
            System.out.println((i + 1) + ". " + Party.get(i).getName()
                    + " | HP " + Party.get(i).getHp()
                    + "/" + Party.get(i).getMaxhp()
                    + " | Lv. " + Party.get(i).getLevel()
                    + " [" + Party.get(i).getType() + "]");
        }
        System.out.println("================");
        System.out.println("1. Replace Jokemon");
        System.out.println("2. Add Jokemon to Party");
        System.out.println("0. Exit List");
        System.out.print("Input: ");
        int input = s.nextInt();
        switch (input) {
            case 1:
                System.out.println("=== JOKEMON PARTY ===");
                for (int i = 0; i < Party.size(); i++) {
                    System.out.println((i + 1) + ". " + Party.get(i).getName()
                            + " | HP " + Party.get(i).getHp()
                            + "/" + Party.get(i).getMaxhp()
                            + " | Lv. " + Party.get(i).getLevel()
                            + " [" + Party.get(i).getType() + "]");
                }
                System.out.println("================");
                System.out.print("Choose a Jokemon to be replaced: ");
                int index = s.nextInt();
                if (index > Party.size()) {
                    System.out.println("Invalid index");
                    setParty();
                } else {
                    viewJokemon();
                    System.out.print("Choose a Jokemon to replace: ");
                    int indextoreplace = s.nextInt();
                    replaceJokemon(index, indextoreplace);
                }
                break;

            case 2:
                if (Party.size() < 6) {
                    viewJokemon();
                    System.out.print("Choose a Jokemon to be included in the party: ");
                    int chosen = s.nextInt() - 1;
                    Party.add(ListJokemon.get(chosen));
                    ListJokemon.remove(chosen);
                } else {
                    System.out.println("Your party is already full, try replacing some");
                    setParty();
                }

                break;

            case 0:
                showMainMenu();
                break;
            default:
                break;
        }
    }

    public void replaceJokemon(int index, int indextoreplace) {
        ListJokemon.add(Party.get(index));
        Party.add(ListJokemon.get(indextoreplace));
        Party.remove(index);
    }

    public void viewEquipment() {
        if (ListEquipment.size() != 0) {
            System.out.println("============================");
            System.out.println("Equipment Inventory");
            for (int i = 0; i < ListEquipment.size(); i++) {
                System.out.println((i + 1) + ". " + ListEquipment.get(i).getType() + " | Lv. "
                        + ListEquipment.get(i).getLevel() + " | ");
                {
                    if (ListEquipment.get(i).getType().equalsIgnoreCase("training scarf")) {
                        System.out
                                .println("Training Scarf Lv. 1 + [Equipped: " + ListEquipment.get(i).getEquippedBy()
                                        + "]");
                    } else if (ListEquipment.get(i).getType().equalsIgnoreCase("chestplate")) {
                        System.out.println("Chestplate Lv. " + ListEquipment.get(i).getLevel() + " | +"
                                + ListEquipment.get(i).getStats() + " HP [Equipped: "
                                + ListEquipment.get(i).getEquippedBy()
                                + "]");
                    } else if (ListEquipment.get(i).getType().equalsIgnoreCase("sword")) {
                        System.out.println("Sword Lv. " + ListEquipment.get(i).getLevel() + " | +"
                                + ListEquipment.get(i).getStats() + " ATK [Equipped: "
                                + ListEquipment.get(i).getEquippedBy() + "]");
                    } else if (ListEquipment.get(i).getType().equalsIgnoreCase("elemental orb")) {
                        System.out.println("Elemental Orb Lv. " + ListEquipment.get(i).getLevel() + " | +"
                                + ListEquipment.get(i).getStats() + " SPECIAL [Equipped: "
                                + ListEquipment.get(i).getEquippedBy() + "]");
                    }
                }
                System.out.println("============================");
                showMainMenu();
            }
        }
        else {
            System.out.println("You don't have any Equipment");
            System.out.println("Returning...");
            showMainMenu();
        }
    }

    public void wildBattle(int average) {
        if (Party.size() == 0) {
            System.out.println("You have an empty party");
            System.out.println("Going back to main menu...\n");
            showMainMenu();
            return;
        }

        Jokemon enemyJokemon = new Jokemon() {
        };
        int typing = r.nextInt(1, 4);
        int min = Math.max(1, average - 3);
        int max = average + 4;
        enemyJokemon.setLevel(r.nextInt(min, max));

        if (typing == 1) {
            enemyJokemon.setType("fire");
            enemyJokemon.setSpecial(r.nextInt(30, 51));
            enemyJokemon.setAtt(enemyJokemon.getLevel() * 3);
            enemyJokemon.setMaxhp(enemyJokemon.getLevel());
        } else if (typing == 2) {
            enemyJokemon.setType("water");
            enemyJokemon.setSpecial(r.nextInt(40, 61));
            enemyJokemon.setAtt(enemyJokemon.getLevel() * 2);
            enemyJokemon.setMaxhp(enemyJokemon.getLevel() * 2);
        } else {
            enemyJokemon.setType("grass");
            enemyJokemon.setSpecial(r.nextInt(3, 11));
            enemyJokemon.setAtt(enemyJokemon.getLevel());
            enemyJokemon.setMaxhp(enemyJokemon.getLevel() * 3);
        }
        enemyJokemon.setHp(enemyJokemon.getMaxhp());

        System.out.println("=== Wild BATTLE ===");

        int activeIndex = 0;
        Jokemon activeJokemon = Party.get(activeIndex);

        while (enemyJokemon.getHp() > 0 && activeIndex < Party.size()) {
            if (activeJokemon.getHp() <= 0) {
                activeIndex++;
                if (activeIndex < Party.size()) {
                    activeJokemon = Party.get(activeIndex);
                    activeJokemon.setHp(1);
                    System.out.println(activeJokemon.getName() + " steps up with 1 HP!");
                } else {
                    break;
                }
            }

            System.out.println("=== " + T.getName() + "'s " + activeJokemon.getName() + " ===");
            System.out.println("Lv. " + activeJokemon.getLevel() + " " + capitalize(activeJokemon.getType()) + "mon");
            System.out.println("HP: " + activeJokemon.getHp() + " / " + activeJokemon.getMaxhp());
            System.out.println("=== Enemy's " + capitalize(enemyJokemon.getType()) + "mon ===");
            System.out.println("Lv. " + enemyJokemon.getLevel() + " | HP: " + enemyJokemon.getHp() + " / "
                    + enemyJokemon.getMaxhp());

            System.out.println(
                    "============================\n" +
                            "1. Attack\n" +
                            "2. Grape soda\n" +
                            "3. Use Jokeball\n" +
                            "4. Use Equipment\n" +
                            "5. RUN");
            System.out.print("Choice: ");
            int choice = s.nextInt();

            switch (choice) {
                case 1:
                    int damage = activeJokemon.getAtt();
                    if (activeJokemon.isWet()) {
                        damage *= 0.85;
                    }
                    enemyJokemon.setHp(enemyJokemon.getHp() - damage);
                    System.out.println(activeJokemon.getName() + " attacked for " + damage + " damage!");

                    if (activeJokemon.getType().equalsIgnoreCase("fire"))
                        Blaze(activeJokemon, enemyJokemon);
                    if (activeJokemon.getType().equalsIgnoreCase("grass"))
                        Bloom(activeJokemon);
                    if (activeJokemon.getType().equalsIgnoreCase("water"))
                        Torrent(activeJokemon, damage, enemyJokemon);
                    break;

                case 2:
                    if (ListGrapeSoda.size() == 0) {
                        System.out.println("You don't have any");
                    } else {
                        System.out.println("You used Grape soda!");
                        activeJokemon.setHp(activeJokemon.getHp() + 20);
                        ListGrapeSoda.remove(0);
                    }
                    break;

                case 3:
                    throwJokeball(enemyJokemon);
                    break;

                case 4:
                    manageEquipment(activeJokemon);
                    break;

                case 5:
                    System.out.println("You ran away...");
                    showMainMenu();
                    return;
            }

            if (enemyJokemon.isBurn()) {
                int burnDamage = 5;
                enemyJokemon.setHp(enemyJokemon.getHp() - burnDamage);
                System.out.println("Burn deals 5 damage to enemy!");
                int roll = r.nextInt(1, 101);
                if (roll <= 30) {
                    enemyJokemon.setBurn(false);
                    System.out.println("Burn has worn off!");
                }
            }

            if (enemyJokemon.getHp() > 0) {
                enemyAttack(enemyJokemon, activeJokemon);
            }
        }

        if (enemyJokemon.getHp() <= 0) {
            System.out.println("You defeated the wild " + capitalize(enemyJokemon.getType()) + "mon!");

            Item rewardBall = new Jokeball();
            rewardBall.setQuantity(1);
            ListJokeball.add(rewardBall);
            System.out.println("You got 1x Jokeball!");

            for (int i = 0; i < 5; i++) {
                GrapeSoda g = new GrapeSoda();
                ListGrapeSoda.add(g);
            }
            System.out.println("You got 5x Grape Soda!");

            Item elementalBall;
            switch (enemyJokemon.getType().toLowerCase()) {
                case "fire":
                    elementalBall = new FireJokeball();
                    break;
                case "water":
                    elementalBall = new WaterJokeball();
                    break;
                case "grass":
                    elementalBall = new GrassJokeball();
                    break;
                default:
                    elementalBall = new Jokeball();
            }
            elementalBall.setQuantity(1);
            ListJokeball.add(elementalBall);
            System.out.println("You got 1x " + elementalBall.getName() + "!");

            for (Jokemon jkm : Party) {
                int expGain = enemyJokemon.getLevel();
                int exp = jkm.getExp() + expGain;
                int level = jkm.getLevel();

                System.out.println(jkm.getName() + " gained " + expGain + " EXP!");

                while (exp >= level) {
                    exp -= level;
                    level++;
                    System.out.println(jkm.getName() + " leveled up to Lv." + level + "!");
                }

                jkm.setExp(exp);
                jkm.setLevel(level);
            }
            showMainMenu();

        } else {
            System.out.println("All your Jokemons have fainted...");
            showMainMenu();
        }
    }

    public void enemyAttack(Jokemon activeJokemon, Jokemon enemyJokemon) {
        int actualAtt = enemyJokemon.getAtt();
        if (enemyJokemon.isWet()) {
            actualAtt = (int) (actualAtt * 0.85);
        }

        int damage = actualAtt;

        if (activeJokemon.getShield() > 0) {
            int shield = activeJokemon.getShield();
            if (damage <= shield) {
                activeJokemon.setShield(shield - damage);
                System.out.println("Shield blocked " + damage + " damage!");
                damage = 0;
            } else {
                damage -= shield;
                System.out.println("Shield blocked " + shield + " damage!");
                activeJokemon.setShield(0);
            }
        }

        activeJokemon.setHp(activeJokemon.getHp() - damage);
        System.out.println("Enemy " + enemyJokemon.getType() + "mon dealt " + damage + " damage!");

        switch (enemyJokemon.getType().toLowerCase()) {
            case "fire":
                Blaze(enemyJokemon, activeJokemon);
                break;
            case "water":
                Torrent(enemyJokemon, damage, activeJokemon);
                break;
            case "grass":
                Bloom(enemyJokemon);
                break;
        }
    }

    private String capitalize(String word) {
        return word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
    }

    public void averageCounter() {
        int keep = 0;
        for (int i = 0; i < Party.size(); i++) {
            int temp = Party.get(i).getLevel();
            keep += temp;
        }
        int average = keep / Party.size();
        wildBattle(average);
    }

    public void Blaze(Jokemon Jokemon, Jokemon enemyJokemon) {
        int roll = r.nextInt(1, 101);
        if (roll <= Jokemon.getSpecial() && !enemyJokemon.isBurn()) {
            enemyJokemon.setBurn(true);
            int damage = Jokemon.getAtt();
            int enemyHP = enemyJokemon.getHp() - damage;
            enemyJokemon.setHp(enemyHP);
            System.out.println(enemyJokemon.getName() + " is burned!");
        }
    }

    public void Torrent(Jokemon Jokemon, int damage, Jokemon enemy) {
        int roll = r.nextInt(1, 101);
        if (roll <= Jokemon.getSpecial()) {
            int bonusDmg = (int) (damage * 0.25);
            enemy.setHp(enemy.getHp() - bonusDmg);
            System.out.println("Torrent triggered! Follow-up dealt " + bonusDmg + " extra damage!");

            if (!enemy.isWet()) {
                enemy.setWet(true);
                System.out.println(enemy.getName() + " is now wet! Enemy ATK -15%!");
            }
        }
    }

    public void Bloom(Jokemon jokemon) {
        int roll = r.nextInt(1, 101);
        if (roll <= jokemon.getSpecial()) {
            int healPercent = r.nextInt(3, 11);
            int healAmount = (int) (jokemon.getMaxhp() * (healPercent / 100.0));
            int newHp = Math.min(jokemon.getHp() + healAmount, jokemon.getMaxhp());
            jokemon.setHp(newHp);
            System.out.println("Bloom activated! Healed " + healAmount + " HP");

            int shieldChance = r.nextInt(1, 101);
            if (shieldChance <= 25) {
                jokemon.setShield(healAmount);
                System.out.println("A shield of " + healAmount + " HP was granted");
            }
        }
    }

    public void throwJokeball(Jokemon enemy) {
        ArrayList<Item> Jokeballs = new ArrayList<>();

        for (Item item : ListJokeball) {
            if (item instanceof Jokeball || item instanceof FireJokeball || item instanceof WaterJokeball
                    || item instanceof GrassJokeball) {
                Jokeballs.add(item);
            }
        }

        if (Jokeballs.isEmpty()) {
            System.out.println("You don't have any Jokeballs");
            return;
        }

        System.out.println("Choose a ball to throw:");
        for (int i = 0; i < Jokeballs.size(); i++) {
            System.out.println((i + 1) + ". " + Jokeballs.get(i).getName() + " x" + Jokeballs.get(i).getQuantity());
        }

        int choice = s.nextInt();
        if (choice < 1 || choice > Jokeballs.size()) {
            System.out.println("Invalid choice.");
            return;
        }

        Item chosenBall = Jokeballs.get(choice - 1);

        if (chosenBall.getQuantity() <= 0) {
            System.out.println("You don't have any of that ball");
            return;
        }

        chosenBall.setQuantity(chosenBall.getQuantity() - 1);
        System.out.println("You threw a " + chosenBall.getName() + "!");

        int X = 1;
        if ((chosenBall instanceof FireJokeball && enemy.getType().equalsIgnoreCase("fire")) ||
                (chosenBall instanceof WaterJokeball && enemy.getType().equalsIgnoreCase("water")) ||
                (chosenBall instanceof GrassJokeball && enemy.getType().equalsIgnoreCase("grass"))) {
            X = 3;
        }

        double chance = (double) X / enemy.getRarity();
        double roll = r.nextDouble();

        if (roll < chance) {
            System.out.println("You caught the wild " + capitalize(enemy.getType()) + "mon!");
            System.out.print("Give it a nickname: ");
            String newName = s.next() + s.nextLine();
            enemy.setName(newName);

            if (Party.size() < 6) {
                Party.add(enemy);
                System.out.println(newName + " has been added to your party!");
            } else {
                ListJokemon.add(enemy);
                System.out.println(newName + " has been sent to your inventory.");
            }

            showMainMenu();
        } else {
            System.out.println("Oh no! It broke free!");
            return;
        }
    }

    public void managebattleEquipment(Jokemon jkm) {
        int selectEquip;
        while (true) {
            System.out.println("=== " + jkm.getName() + "'s EQUIPMENT ===");
            if (jkm.getEquippedEquipment() == null) {
                System.out.println("Current Equipment: NONE");
            } else {
                System.out.println("Current Equipment: " + jkm.getEquippedEquipment().getType());
            }
            viewEquipment();
            System.out.print("Select Equipment: ");
            selectEquip = s.nextInt();
            if (selectEquip < 0 || selectEquip > ListEquipment.size()) {
                System.out.println("Should have chosen something..");
                break;
            } else {
                ListEquipment.add(jkm.getEquippedEquipment());
                jkm.setEquippedEquipment(ListEquipment.get(selectEquip - 1));
                ListEquipment.remove(selectEquip);
                showMainMenu();
                break;
            }
        }
    }

    public void trainerBattle(int average) {
        if (Party.size() == 0) {
            System.out.println("You have an empty party");
            System.out.println("Going back to main menu...\n");
            showMainMenu();
            return;
        }

        int enemyPartySize = r.nextInt(3, 7);
        ArrayList<Jokemon> enemyParty = new ArrayList<>();
        for (int i = 0; i < enemyPartySize; i++) {
            Jokemon enemy = new Jokemon() {
            };
            int typing = r.nextInt(1, 4);
            int min = Math.max(1, average - 3);
            int max = average + 4;
            enemy.setLevel(r.nextInt(min, max));

            if (typing == 1) {
                enemy.setType("fire");
                enemy.setSpecial(r.nextInt(30, 51));
                enemy.setAtt(enemy.getLevel() * 3);
                enemy.setMaxhp(enemy.getLevel());
            } else if (typing == 2) {
                enemy.setType("water");
                enemy.setSpecial(r.nextInt(40, 61));
                enemy.setAtt(enemy.getLevel() * 2);
                enemy.setMaxhp(enemy.getLevel() * 2);
            } else {
                enemy.setType("grass");
                enemy.setSpecial(r.nextInt(3, 11));
                enemy.setAtt(enemy.getLevel());
                enemy.setMaxhp(enemy.getLevel() * 3);
            }
            enemy.setHp(enemy.getMaxhp());
            enemyParty.add(enemy);
        }

        System.out.println("=== TRAINER BATTLE ===");

        int activeIndex = 0;
        Jokemon activeJokemon = Party.get(activeIndex);
        int enemyIndex = 0;
        Jokemon enemyJokemon = enemyParty.get(enemyIndex);

        while (enemyIndex < enemyParty.size() && activeIndex < Party.size()) {
            if (activeJokemon.getHp() <= 0) {
                activeIndex++;
                if (activeIndex < Party.size()) {
                    activeJokemon = Party.get(activeIndex);
                    activeJokemon.setHp(1);
                    System.out.println(activeJokemon.getName() + " steps up with 1 HP!");
                } else {
                    break;
                }
            }

            if (enemyJokemon.getHp() <= 0) {
                enemyIndex++;
                if (enemyIndex < enemyParty.size()) {
                    enemyJokemon = enemyParty.get(enemyIndex);
                    System.out.println("Another enemy Jokemon enters the battle!");
                } else {
                    break;
                }
            }

            System.out.println("=== " + T.getName() + "'s " + activeJokemon.getName() + " ===");
            System.out.println("Lv. " + activeJokemon.getLevel() + " " + capitalize(activeJokemon.getType()) + "mon");
            System.out.println("HP: " + activeJokemon.getHp() + " / " + activeJokemon.getMaxhp());
            System.out.println("=== Enemy's " + capitalize(enemyJokemon.getType()) + "mon ===");
            System.out.println("Lv. " + enemyJokemon.getLevel() + " | HP: " + enemyJokemon.getHp() + " / "
                    + enemyJokemon.getMaxhp());

            System.out.println(
                    "============================\n" +
                            "1. Attack\n" +
                            "2. Grape soda\n" +
                            "3. Use Equipment\n" +
                            "4. RUN");
            System.out.print("Choice: ");
            int choice = s.nextInt();

            switch (choice) {
                case 1:
                    int damage = activeJokemon.getAtt();
                    if (activeJokemon.isWet()) {
                        damage *= 0.85;
                    }
                    enemyJokemon.setHp(enemyJokemon.getHp() - damage);
                    System.out.println(activeJokemon.getName() + " attacked for " + damage + " damage!");

                    if (activeJokemon.getType().equalsIgnoreCase("fire"))
                        Blaze(activeJokemon, enemyJokemon);
                    if (activeJokemon.getType().equalsIgnoreCase("grass"))
                        Bloom(activeJokemon);
                    if (activeJokemon.getType().equalsIgnoreCase("water"))
                        Torrent(activeJokemon, damage, enemyJokemon);
                    break;

                case 2:
                    if (ListGrapeSoda.size() == 0) {
                        System.out.println("You don't have any");
                    } else {
                        System.out.println("You used Grape soda!");
                        activeJokemon.setHp(activeJokemon.getHp() + 20);
                        ListGrapeSoda.remove(0);
                    }
                    break;

                case 3:
                    manageEquipment(activeJokemon);
                    break;

                case 4:
                    System.out.println("You ran away...");
                    showMainMenu();
                    return;
            }

            if (enemyJokemon.isBurn()) {
                int burnDamage = 5;
                enemyJokemon.setHp(enemyJokemon.getHp() - burnDamage);
                System.out.println("Burn deals 5 damage to enemy!");
                int roll = r.nextInt(1, 101);
                if (roll <= 30) {
                    enemyJokemon.setBurn(false);
                    System.out.println("Burn has worn off!");
                }
            }

            if (enemyJokemon.getHp() > 0) {
                enemyAttack(enemyJokemon, activeJokemon);
            }
        }

        if (enemyIndex >= enemyParty.size()) {
            System.out.println("You defeated the enemy trainer!");

            int totalLevel = 0;
            for (Jokemon j : Party) {
                totalLevel += j.getLevel();
            }
            int avgLevel = totalLevel / Party.size();

            for (int i = 0; i < 2; i++) {
                Equipment reward = getRandomEquipment(avgLevel);
                ListEquipment.add(reward);
                System.out.println("You got 1x " + reward.getType() + "!");
            }
            if (r.nextInt(1, 101) <= 50) {
                Equipment bonus = getRandomEquipment(avgLevel);
                ListEquipment.add(bonus);
                System.out.println("Lucky! You got bonus 1x " + bonus.getType() + "!");
            }

            for (Jokemon jkm : Party) {
                int expGain = avgLevel;
                int exp = jkm.getExp() + expGain;
                int level = jkm.getLevel();

                System.out.println(jkm.getName() + " gained " + expGain + " EXP!");
                while (exp >= level) {
                    exp -= level;
                    level++;
                    System.out.println(jkm.getName() + " leveled up to Lv." + level + "!");
                }

                jkm.setExp(exp);
                jkm.setLevel(level);
            }
            showMainMenu();

        } else {
            System.out.println("All your Jokemons have fainted...");
            showMainMenu();
        }
    }

    public Equipment getRandomEquipment(int avgLevel) {
        int level = r.nextInt(Math.max(1, avgLevel - 3), avgLevel + 4);
        int choice = r.nextInt(4);
        Equipment e;

        switch (choice) {
            case 0:
                e = new Sword();
                break;
            case 1:
                e = new Chestplate();
                break;
            case 2:
                e = new ElementalOrb();
                break;
            default:
                e = new TrainingScarf();
                break;
        }

        e.setLevel(level);
        return e;
    }

    public void averageCounter2() {
        int keep = 0;
        for (int i = 0; i < Party.size(); i++) {
            int temp = Party.get(i).getLevel();
            keep += temp;
        }
        int average = keep / Party.size();
        trainerBattle(average);
    }
}
