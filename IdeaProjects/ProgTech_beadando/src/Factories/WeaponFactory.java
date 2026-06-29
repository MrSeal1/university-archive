package Factories;

import Core.Weapon;
import Weapons.Axe;
import Weapons.Staff;
import Weapons.Sword;
import Weapons.WeaponType;

public class WeaponFactory {

    public Weapon createWeapon(WeaponType type) {
        switch (type) {
            case Axe:
                return new Axe();
            case Sword:
                return new Sword();
            case Staff:
                return new Staff();
            default:
                return null;
        }
    }
}
