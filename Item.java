public class Item {
   private String itemType;
   public boolean canEquipHand = false;
   public boolean canEquipBody = false;
   private boolean isEquipped;
   private int AC = 0;
   private int damage = 0;
   private int attack = 0;
   private final String[] itemTypes = {
            "Rusty Sword",
            "Healing Potion",
            "Torch",
            "Ancient Scroll",
            "Leather Armor",
            "Silver Key",
            "Magic Amulet",
            "Goblin Dagger",
            "Spellbook of Fire",
            "Bag of Gold Coins",
            "Mysterious Rune Stone",
            "Skeleton Bone",
            "Cursed Ring",
            "Silver Sword",
            "Potion of Invisibility",
            "Iron Shield",
            "Dragon Egg",
            "Trap Disarming Kit",
            "Crystal Orb",
            "Venomous Dagger",
            "Tattered Map",
            "Plate Armor"
        };
   public int getAC(){
      return AC;
   }
   public void setItemValues(){
      if(itemType.equals("Rusty Sword")){
         canEquipHand=true;
         damage = 6;
         attack = 4;
      }
      else if(itemType.equals("Torch")){
        canEquipHand=true;
         damage = 6;
         attack = 1;
      }
      else if(itemType.equals("Leather Armor")){
       canEquipBody=true;
       AC=3;
      }
      else if(itemType.equals("Goblin Dagger")){
         canEquipHand=true;
         damage = 8;
         attack = 4;
      }
      else if(itemType.equals("Spellbook of Fire")){
         canEquipHand = true;
         damage = 30;
         attack = 1;
      }
      else if(itemType.equals("Iron Shield")){
         canEquipHand = true;
         AC=5;
      }
      else if(itemType.equals("Venomous Dagger")){
         canEquipHand=true;
         damage = 33;
         attack = 5;
      }
      else if(itemType.equals("Dragon Egg")){
         canEquipHand=true;
         damage = 5000;
         attack = 40;
      }
      else if(itemType.equals("Silver Sword")){
         canEquipHand=true;
         damage = 45;
         attack = 5;
      }
      else if(itemType.equals("Plate Armor")){
         canEquipBody=true;
         AC = 10;
      }
      else if(itemType.equals("Magic Amulet")){
         canEquipBody=true;
         AC = 5;
      }
      
   }

   public Item() {
      // TODO: Pick a random item type from itemTypes
      int num = (int)(Math.random()*itemTypes.length);
      itemType = itemTypes[num];
   }
   public Item(String string){
      damage = 0;
      attack = 0;
      AC = 0;
   }
   
   public String getItemType() {
      return this.itemType;
   }
   public boolean getCanEquipHand(){
      return canEquipHand;
   }
   public boolean getCanEquipBody(){
      return canEquipBody;
   }
   public int getDamage(){
      return damage;
   }
   public int getAttack(){
      return attack;
   }
   public String toString() {
      // TODO: Build a descriptive String for use by other methods
      return "a "+ itemType+".";
   }
}