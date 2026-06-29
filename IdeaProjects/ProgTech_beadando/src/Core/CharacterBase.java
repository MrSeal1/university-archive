package Core;

import Abilities.Ability;

public abstract class CharacterBase implements Character {
    private String name;
    private String className;
    private Weapon weapon;

    private int HP;
    private int MP;

    protected Stats stats;
    protected Ability ability;


    @Override
    public String getClassName() {
        return this.className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public int getHP() {
        return HP;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public int getMP() {
        return MP;
    }

    public void setMP(int MP) {
        this.MP = MP;
    }

    public int getStrength() {
        return this.stats.getStrength();
    }

    public void setStrength(int strength) {
        this.stats.setStrength(strength);
    }

    public int getAgility() {
        return this.stats.getAgility();
    }

    public void setAgility(int agility) {
        this.stats.setAgility(agility);
    }

    public int getIntelligence() {
        return this.stats.getIntelligence();
    }

    public void setIntelligence(int intelligence) {
        this.stats.setIntelligence(intelligence);
    }

    public void useClassAbility() {
        this.ability.execute(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name + ", the " + className);
        sb.append("\n------------------------------");
        sb.append("\nHP: " + HP);
        sb.append("\nMP: " + MP);
        sb.append("\nCurrent weapon: " + weapon.getWeaponName());
        sb.append("\nStats: ");
        sb.append(stats.toString());

        return sb.toString();
    }
}
