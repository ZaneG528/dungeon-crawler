import java.util.ArrayList;

public class Room {
   private ArrayList<Item> itemsInRoom;
   private ArrayList<Monster> monstersInRoom;
   private final int maxNumberOfMonsters = 2;
   private final int maxNumberOfItems = 2;
   
   public Room() {
      // TODO: Generate a random number of monsters and items between 1 and max (inclusive)
      itemsInRoom = new ArrayList<Item>();
      monstersInRoom = new ArrayList<Monster>();
      int mons = (int)(Math.random()*maxNumberOfMonsters)+1;
      for(int i = 0; i<mons;i++){
            Monster monster = new Monster();
            if(monster.getMonsterType() == "Lich"||monster.getMonsterType()=="Ancient Dragon"||monster.getMonsterType()=="Cave Serpent"){
               i = mons;
            }
            monstersInRoom.add(monster);
         }    
      int items = (int)(Math.random()*maxNumberOfItems)+1;
      for(int i = 0;i<items;i++){
            Item item = new Item();
            if(item.getItemType() == "Dragon Egg"){
               i = items;
            }
            itemsInRoom.add(item);
         }
         
      // TODO: Create the ArrayLists to hold the Items and Monsters in the Room and populate them with Monsters and Items
      
   }
   public ArrayList<Item> getItems(){
      return itemsInRoom;      
   }
   public void removeItem(Item item){
      itemsInRoom.remove(item);
   }
   public void addItem(Item item){
      itemsInRoom.add(item);
   }
   public ArrayList<Monster> getMonsters(){
      return monstersInRoom;
   }
   public String toString() {
      String returnString = "Items in room: " + itemsInRoom+" Monsters in room: "+ monstersInRoom + ".";

      // TODO: build a returnString that nicely formats the Monsters and Items in the Room
      // HINT: Use a for-each loop to go through the ArrayLists
      return returnString;
   }
   public void remove(Monster monster){
      monstersInRoom.remove(monster);
   }

   }