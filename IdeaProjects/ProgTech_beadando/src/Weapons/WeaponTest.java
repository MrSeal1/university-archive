package Weapons;

import Core.Weapon;
import static org.junit.jupiter.api.Assertions.assertEquals;

import Factories.WeaponFactory;
import org.junit.jupiter.api.Test;

public class WeaponTest {
    @Test
    void swordNameTest() {
        Weapon sword = new Sword();
        String name = sword.getWeaponName();

        assertEquals("Sword", name);
    }

    @Test
    void swordDamageTest() {
        Weapon sword = new Sword();
        int damage = sword.getDamage();

        assertEquals(10, damage);
    }

    @Test
    void weaponFactoryTest() {
        WeaponFactory weaponFactory = new WeaponFactory();
        Weapon weapon = weaponFactory.createWeapon(WeaponType.Sword);
        assertEquals("Sword", weapon.getWeaponName());
    }
}
