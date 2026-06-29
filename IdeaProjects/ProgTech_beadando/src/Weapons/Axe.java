package Weapons;

import Core.Weapon;
import Util.Logger;

public class Axe implements Weapon {
    private String name = "Axe";
    private int damage = 20;

    @Override
    public String getWeaponName() {
        return name;
    }

    @Override
    public void attackWithWeapon() {
        Logger.getInstance().log(this.getWeaponName() + " chops for " + this.getDamage() + " damage!");
        //System.out.println(this.getWeaponName() + " chops for " + this.getDamage() + " damage!");
    }

    @Override
    public int getDamage() {
        return damage;
    }
}
