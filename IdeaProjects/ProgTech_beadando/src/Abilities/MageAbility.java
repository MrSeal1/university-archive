package Abilities;

import Core.CharacterBase;
import Util.Logger;

public class MageAbility implements Ability{
    @Override
    public void execute(CharacterBase character) {
        int currentMP = character.getMP();
        character.setMP(currentMP + 20);

        int currentInt = character.getIntelligence();
        character.setIntelligence(currentInt + 5);

        Logger.getInstance().log(character.getName() + " uses the Mage ability! MP+20, INT+5!");
        //System.out.println(character.getName() + " uses the Mage ability! MP+20, INT+5!");
    }
}
