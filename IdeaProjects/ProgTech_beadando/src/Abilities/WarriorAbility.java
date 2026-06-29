package Abilities;

import Core.CharacterBase;
import Util.Logger;

public class WarriorAbility implements Ability{

    @Override
    public void execute(CharacterBase character) {
        int currentStr = character.getStrength();
        character.setStrength(currentStr + 10);

        int currentHP = character.getHP();
        character.setHP(currentHP + 10);

        Logger.getInstance().log(character.getName()+ " uses the Warrior ability! STR+10, HP+10!");
        //System.out.println(character.getName()+ " uses the Warrior ability! STR+10, HP+10!");
    }
}
