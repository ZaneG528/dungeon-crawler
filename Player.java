import java.util.ArrayList;

public class Player {
   private ArrayList<Item> inventory;
   private Item body;
   private Item hand;
   private String playerName;
   private int health;
   private int currentX;
   private int currentY;
   private int AC = 10;
   private int attack = 0;
   private int damage = 2;
   

   public Player(int health, String playerName, int startingX, int startingY) {
      // set the health and playerName to the passed parameters
      this.health = health;
      this.playerName = playerName;      
      
      // TODO: create the empty Inventory
      inventory = new ArrayList<Item>();
      // TODO: set the startingX and Y of the player
      this.currentX = startingX;
      this.currentY = startingY;
   }

   public void addItemToInventory(Item item) {
      // TODO: add an item to inventory
      inventory.add(item);
   }
   
   public Item removeItemFromInventory(Item item) {
      // TODO: remove an item to inventory. Return the Item so it can returned to the Room that it is in
      inventory.remove(item);
      return item;
   }
   
   public ArrayList<Item> getItems(){
      return inventory;
   }
   public void setHealth(int i){
      health = i;
   }
   public boolean hasItem(String itemName) {
      if(inventory.contains(itemName)){
         return true;
      }
      else{
         return false;
      }
   }
   public ArrayList<Item> getInventory(){
      return inventory;
   }
   public Item getBody(){
      return body;
   }
   public Item getHand(){
      return hand;
   }
   public void equip(Item item){
      if(item.getCanEquipBody()==true){
         body = item;
      }
      else if(item.getCanEquipHand() == true){
         hand = item;
      }
   }
   public void unequip(String string){
      if(string.equals("BODY")){
         body = null;
      }
      else if (string.equals("HAND")){
         hand = null;
      }
   }
   public String look(Map map) {
      // TODO: This method will take the player's current X and Y, and return the contents of the room
      // they are in with a descriptive String
      // HINT: Use map.getRoom(currentX, currentY) and call toString()
      Room cRoom = map.getRoom(currentY, currentX);
      return cRoom.toString();
   }
   public void moveTo(int x, int y) {
      // TODO: Update the Player's currentX and currentY values.
      currentX=x;
      currentY=y;
   }
   public void moveX(int x){
      currentX+=x;
   }
   public void moveY(int y){
      currentY+=y;
   }
   public int getX(){
      return currentX;
   }
   public int getY(){
      return currentY;
   }
   public int getAC(){
      return AC;
   }
   public int getAttack(){
      return attack;
   }
   public int getDamage(){
      return damage;
   }
   public int getHealth(){
      return health;
   }
   public void setAC(int i){
      AC = 10+i;
   }
   public void setAttack(int i){
      attack = i;
   }
   public void setDamage(int i){
      damage = i;
   }
   public void resetAC(){
      AC =10;
   }
   public void resetAttack(){
      attack = 0;
   }
   public void resetDamage(){
      damage=2;
      }
   
   public void damage(int i){
      health-=i;
   }
   public void printCombatValues(){
      System.out.println("Player: Health: "+health+". AC: "+AC+". "+"Damage: "+damage+". Attack: "+attack);
   }
   
   public Room getRoom(Map map){
      // TODO: return the room object that the player is currently in, given the Map that was passed
      return map.getRoom(currentY,currentX);
   }
}