import Abilities.KnightAbility;
import Abilities.MageAbility;
import Abilities.WarriorAbility;
import Characters.Knight;
import Characters.Mage;
import Characters.Warrior;
import Core.CharacterBase;
import Factories.WeaponFactory;
import Util.Logger;
import Weapons.WeaponType;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Logger logger = Logger.getInstance();

        CharacterBase playerCharacter = null;

        WeaponFactory weaponFactory = new WeaponFactory();

        while(true) {
            if(playerCharacter == null) {
                System.out.println("Welcome to the character creator!");

                System.out.println("Enter your character's name:");
                String charName = scanner.nextLine();

                String className = null;
                while(className == null) {
                    System.out.println("Choose your character's class: Warrior, Mage, Knight");
                    String inputClass = scanner.nextLine().toLowerCase();

                    switch(inputClass) {
                        case "warrior":
                            className = "Warrior";
                            break;
                        case "mage":
                            className= "Mage";
                            break;
                        case "knight":
                            className = "Knight";
                            break;
                        default:
                            System.out.println("Incorrect class name, try again.");
                            break;
                    }
                }

                switch(className) {
                    case "Warrior":
                        playerCharacter = Warrior.builder(charName)
                                .HP(125)
                                .MP(30)
                                .agility(3)
                                .strength(10)
                                .intelligence(3)
                                .weapon(weaponFactory.createWeapon(WeaponType.Axe))
                                .ability(new WarriorAbility())
                                .build();
                        break;
                    case "Mage":
                        playerCharacter = Mage.builder(charName)
                                .HP(50)
                                .MP(100)
                                .agility(5)
                                .strength(3)
                                .intelligence(10)
                                .weapon(weaponFactory.createWeapon(WeaponType.Staff))
                                .ability(new MageAbility())
                                .build();
                        break;
                    case "Knight":
                        playerCharacter = Knight.builder(charName)
                                .HP(100)
                                .MP(50)
                                .agility(4)
                                .strength(7)
                                .intelligence(5)
                                .weapon(weaponFactory.createWeapon(WeaponType.Sword))
                                .ability(new KnightAbility())
                                .build();
                        break;
                    default:
                        logger.log("Something unexpected happened during character creation...");
                        break;
                }

                System.out.println("Character created successfully!");
                System.out.println("Your character:");
                System.out.println(playerCharacter.toString());

                logger.log(charName + " has been created.");

            }

            else {
                System.out.println();
                System.out.println("What would you like to do?");
                System.out.println("Current actions: attack, ability, exit");

                String action = scanner.nextLine().toLowerCase();

                switch(action) {
                    case "attack":
                        playerCharacter.getWeapon().attackWithWeapon();
                        break;
                    case "ability":
                        playerCharacter.useClassAbility();
                        break;
                    case "exit":
                        System.out.println("You chose to exit the game. Goodbye!");
                        logger.log("Game shutting down...");
                        return;
                    default:
                        System.out.println("Action not recognized. Try again.");
                        break;
                }
            }
        }

    }
}