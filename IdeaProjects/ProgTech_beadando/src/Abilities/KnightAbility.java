package Abilities;

import Core.CharacterBase;
import Util.Logger;

public class KnightAbility implements Ability{
    @Override
    public void execute(CharacterBase character) {
        int currentAg = character.getAgility();
        character.setAgility(currentAg + 10);

        int currentStr = character.getStrength();
        character.setStrength(currentStr + 5);

        Logger.getInstance().log(character.getName() + " uses the Knight ability! AG+10, STR+5!");
        //System.out.println(character.getName() + " uses the Knight ability! AG+10, STR+5!");
    }
}
