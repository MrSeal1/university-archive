package Weapons;

import Core.Weapon;
import Util.Logger;

public class Sword implements Weapon {
    private String name = "Sword";
    private int damage = 10;

    @Override
    public String getWeaponName() {
        return name;
    }

    @Override
    public void attackWithWeapon() {
        Logger.getInstance().log(this.getWeaponName() + " swings for " + this.getDamage() + " damage!");
        //System.out.println(this.getWeaponName() + " swings for " + this.getDamage() + " damage!");
    }

    @Override
    public int getDamage() {
        return this.damage;
    }
}
