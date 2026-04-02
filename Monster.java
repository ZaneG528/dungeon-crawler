public class Monster {
private String monsterType;
   private final String[] monsterTypes = {
            "Goblin",
            "Skeleton Warrior",
            "Zombie",
            "Orc",
            "Dark Sorcerer",
            "Giant Spider",
            "Vampire Bat",
            "Slime",
            "Mimic",
            "Lich",
            "Troll",
            "Werewolf",
            "Gargoyle",
            "Wraith",
            "Minotaur",
            "Basilisk",
            "Doppelgänger",
            "Demon Hound",
            "Cave Serpent",
            "Ancient Dragon"
        };
        
   public final String[] modifiers = 
   {
      "frightening",
      "scary",
      "terrifying",
      "spine-chilling",
      "blood-curdling",
      "horrifying",
      "apalling",
      "fearsome",
      "sinister"
   };
   public Monster() {
      // TODO: Pick a random monster type from monsterTypes
      int num = (int)(Math.random()*monsterTypes.length);
      monsterType = monsterTypes[num];
   }
   
   
   public String getMonsterType() {
      return this.monsterType;
   }
   
   public String toString() {
      // TODO: Build a descriptive String for use by other methods
      if(monsterType == "Basilisk"){
         return "a petrifying Basilisk.";
      }
      int ranNum = (int)(modifiers.length*Math.random());
      return "a "+ modifiers[ranNum] + " "+monsterType + ".";
   }
}