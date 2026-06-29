package Weapons;

import Core.Weapon;
import Util.Logger;

public class Staff implements Weapon {
    private String name = "Staff";
    private int damage = 5;

    @Override
    public String getWeaponName() {
        return name;
    }

    @Override
    public void attackWithWeapon() {
        Logger.getInstance().log("Spell cast with " + this.getWeaponName() + " deals " + this.getDamage() + " damage!");
        //System.out.println("Spell cast with " + this.getWeaponName() + " deals " + this.getDamage() + " damage!");
    }

    @Override
    public int getDamage() {
        return damage;
    }
}
