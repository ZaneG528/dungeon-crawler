public class Monster {
private String monsterType;
private int health;
private int AC;
private boolean combatStart;
private String strong = "";
private int damage;

   private final String[] monsterTypes = {
            "Goblin",
            "Skeleton Warrior",
            "Zombie",
            "Orc",
            "Dark Sorcerer",
            "Giant Spider",
            "Vampire Bat",
            "Gelatinous Cube",
            "Mimic",
            "Lich",
            "Troll",
            "Werewolf",
            "Gargoyle",
            "Wraith",
            "Minotaur",
            "Basilisk",
            "Gnoll",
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
   public int getHealth(){
      return health;
   }
   public void setHealth(int i){
      health = i;
   }
   public int getAC(){
      return AC;
   }
   public int getDamage(){
      return damage;
   }
   public void combatValues(){
   combatStart = true;      
      if(monsterType.equals("Goblin")){
         health = 16;
         AC = 12;
         damage = 4;
      }      
      else if(monsterType.equals("Skeleton Warrior")){
         health = 25;
         AC = 10;
         damage = 6;
      }      
      else if(monsterType.equals("Zombie")){
         health = 30;
         AC = 8;
         damage = 3;
      }      
      else if(monsterType.equals("Orc")){
         health = 110;
         AC = 9;
         damage = 11;
      }      
      else if(monsterType.equals("Dark Sorcerer")){
         health = 100;
         AC = 10;
         damage = 10000;
      }      
      else if(monsterType.equals("Giant Spider")){
         health = 50;
         AC = 8;
         damage = 5;
      }      
      else if(monsterType.equals("Vampire Bat")){
         health = 6;
         AC = 15;
         damage = 2;
      }      
      else if(monsterType.equals("Gelatinous Cube")){
         health = 125;
         AC = 2;
         damage = 5;
      }      
      else if(monsterType.equals("Mimic")){
         health = 75;
         AC = 14;
         damage = 8;
      }      
      else if(monsterType.equals("Troll")){
         health = 200;
         AC = 10;
         damage = 15;
      }      
      else if(monsterType.equals("Werewolf")){
         health = 300;
         AC = 17;
         damage = 15;
      }      
      else if(monsterType.equals("Wraith")){
         health = 1;
         AC = 1;
         damage = 6;
      }   
            
      else if(monsterType.equals("Gargoyle")){
         health = 150;
         AC = 16;
         damage = 10;
      }      
      else if(monsterType.equals("Minotaur")){
         health = 200;
         AC = 12;
         damage = 15;
      }           
      else if(monsterType.equals("Gnoll")){
         health = 30;
         AC = 12;
         damage = 4;
      } 
      else if(monsterType.equals("Basilisk")){
         health = 270;
         AC = 17;
         damage = 15;
      }
      else if(monsterType.equals("Demon Hound")){
         health = 250;
         AC = 16;
         damage = 12;
      }      
      else if(monsterType.equals("Cave Serpent")){
         health = 350;
         AC = 19;
         damage = 20;
      }      
      else if(monsterType.equals("Ancient Dragon")){
         health = 546;
         AC = 22;
         damage = 50;
      } 
      else if(monsterType.equals("Lich")){
         health = 260;
         AC = 13;
      }
      int monsterRan = (int)(health*(Math.random()*0.4+0.8));
      health = monsterRan;
     if (monsterType=="Wraith")
      health =1;
   }
   public String getMonsterType() {
      return this.monsterType;
   }
   public boolean getCombatStart(){
      return combatStart;
   } 
   public void printCombatValues(){
      System.out.println("\n"+"Health: "+health + ". AC "+AC+".");
   }
   public void damageMonster(int i){
      health-=i;
   }
   
   public String toString() {
      // TODO: Build a descriptive String for use by other methods
      if(monsterType == "Basilisk"){
         return "a petrifying Basilisk.";
      }
      int ranNum = (int)(modifiers.length*Math.random());
      if(strong.equals("")){
      strong = modifiers[ranNum];
      return "a "+ strong + " "+monsterType + ".";
      }
      else{
      return "a "+ strong + " "+monsterType + ".";
      }
      }
}