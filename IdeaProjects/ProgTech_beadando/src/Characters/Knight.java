package Characters;

import Abilities.Ability;
import Core.CharacterBase;
import Core.Stats;
import Core.Weapon;

public class Knight extends CharacterBase {

    public Knight(Builder builder) {
        this.setName(builder.name);
        this.setClassName(builder.className);
        this.setHP(builder.HP);
        this.setMP(builder.MP);
        this.setWeapon(builder.weapon);
        this.ability = builder.ability;
    }

    public static Builder builder(String name) {
        return new Builder(name);
    }

    public static class Builder {
        private String name;
        private String className = "Knight";
        private Weapon weapon;

        private int HP;
        private int MP;

        private int strength;
        private int agility;
        private int intelligence;

        private Ability ability;

        public Builder(String name) {
            this.name = name;
        }

        public Builder weapon(Weapon weapon) {
            this.weapon = weapon;
            return this;
        }

        public Builder HP(int HP) {
            this.HP = HP;
            return this;
        }

        public Builder MP(int MP) {
            this.MP = MP;
            return this;
        }

        public Builder strength(int strength) {
            this.strength = strength;
            return this;
        }

        public Builder agility(int agility) {
            this.agility = agility;
            return this;
        }

        public Builder intelligence(int intelligence) {
            this.intelligence = intelligence;
            return this;
        }

        public Builder ability(Ability ability) {
            this.ability = ability;
            return this;
        }

        public Knight build() {
            Stats charStats = new Stats(this.strength, this.agility, this.intelligence);
            Knight knight = new Knight(this);
            knight.stats = charStats;
            return knight;
        }
    }
}
