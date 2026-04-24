import java.util.Scanner;

public class Game {   
   public static void main(String[] args) {
      boolean exitGame = false;
      Room currentRoom = new Room();
      Game game = new Game();
      Map dungeonMap = new Map(4, 4);
      boolean combatLoop=false;
      Scanner scanner = new Scanner(System.in);
      //int roll = (int)(Math.random()*20)+1;
      Monster currentFight = new Monster();
      
      // TODO: Create a Map which populates each element of the grid with a Room
      // that contains a random assortment of Monsters and Items

      //Player player = new Player(100,"Ojer", dungeonMap.ranRow(), dungeonMap.ranCol());
      Player player = new Player(100,"Ojer", 0, 0);
      currentRoom=dungeonMap.getRoom(player.getY(),player.getX());
      // TODO: Create a Player at a random location in the Map
      // HINT: Generate random row/column values using Math.random()
      // and pass them into the Player constructor
            
      System.out.println("Type Commands for command list.");
      while (exitGame != true) {
            System.out.print("Enter command: ");
            String input = scanner.nextLine().toUpperCase();
                        
            if (input.equals("EXIT")) {
                System.out.println("Exiting game. Goodbye!");
                exitGame = true;
            }
            else if(input.equals("COMMANDS")){
               System.out.print("Exit, ");
               System.out.print("Look, ");
               System.out.print("Equip, ");
               System.out.print("Unequip, ");
               System.out.println("Equipped, ");
               System.out.print("Inventory, ");
               System.out.print("Take, ");
               System.out.print("Drop, ");
               System.out.println("Player Stats");
               System.out.print("Move Up/Down/Left/Right, ");
               System.out.println("Fight");
               System.out.println("In combat: Attack, Run");
            }
            else if (input.equals("LOOK") || input.equals("SEARCH")) {
               System.out.println(currentRoom);
               System.out.print("Player position: "+player.getX()+", ");
               System.out.println(player.getY());
            }
            else if (input.equals("UNEQUIP")){
              if(player.getHand()!=null)
                System.out.println("Hand: "+player.getHand());
              if(player.getBody()!=null)
                System.out.println("Body: "+player.getBody());
               if(scanner.hasNextLine()){
                  String un = scanner.nextLine();
                  un = un.toUpperCase();
                  System.out.println(un);
                  if(un.equals("HAND")){
                     player.addItemToInventory(player.getHand());
                     if(player.getHand().getAC()!=0)
                     player.resetAC();
                     if(player.getHand().getAttack()!=0)
                     player.resetAttack();
                     if(player.getHand().getDamage()!=0)
                     player.resetDamage();
                     player.unequip(un);
                  }
                  else if(un.equals("BODY")){
                     player.addItemToInventory(player.getBody());
                     player.resetAC();
                     player.unequip(un);
                  }
                  else
                  System.out.println("Not valid equip spot.");
               }
            }
            else if (input.equals("FIGHT")){
            int number = 0;
               for(Monster monster:currentRoom.getMonsters()){
               number++;
               if(monster.getCombatStart()!=true)
                  monster.combatValues();
                  System.out.print(number+". "+monster.getMonsterType());
                  //System.out.println(monster.getHealth());
                  monster.printCombatValues();
                //  int i = 0;
               //for(Monster a:currentRoom.getMonsters()){
               //   i++;
               //   System.out.println(i+". "+ a);
               //}
               }
               player.printCombatValues();
               boolean loop = true;
               int increment = 0;
               Monster monster = new Monster();
            while(loop){   
               //String takeInput = scanner.nextString();
               if(scanner.hasNextInt()){
                  int takeInput = scanner.nextInt();
                  if(takeInput > 0&&takeInput<=currentRoom.getMonsters().size()){
                     monster = currentRoom.getMonsters().get(takeInput-1);
                     loop = false;
                     System.out.print("Fighting "+monster.getMonsterType());
                     monster.printCombatValues();
                     combatLoop = true;
                     player.printCombatValues();
                     currentFight = monster;
                     scanner = new Scanner(System.in);
                   }
                   else if(takeInput==0){
                   loop=false;
                   scanner = new Scanner(System.in);
                   }
                   else{
                   
                  System.out.println("Enter valid number");
                  loop = false;
                  scanner = new Scanner(System.in);
                   }
               }
               else{
                  System.out.println("Enter valid number");
                  loop=false;
                  scanner = new Scanner(System.in);
               }
            }
            }
            
            else if (input.equals("EQUIPED")){
                     if(player.getHand()!=null)
                     System.out.println("Holding: "+player.getHand());
                     if(player.getBody()!=null)
                     System.out.println("Wearing: "+player.getBody());
            }
            else if (input.equals("INVENTORY")){
            if(player.getInventory().size()>0){
               System.out.println(player.getInventory());
               }
            else
            System.out.println("Nothing in inventory.");
            }
            
            else if(input.equals("TAKE")){
               int i = 0;
               for(Item a:currentRoom.getItems()){
                  i++;
                  System.out.println(i+". "+ a);
               }
               boolean loop = true;
               int increment = 0;
            while(loop){   
               //String takeInput = scanner.nextString();
               if(scanner.hasNextInt()){
                  int takeInput = scanner.nextInt();
                  if(takeInput > 0&&takeInput<=currentRoom.getItems().size()){
                     Item temp = currentRoom.getItems().get(takeInput-1);
                     currentRoom.removeItem(temp);
                     player.addItemToInventory(temp);
                     loop = false;
                     scanner = new Scanner(System.in);
                     
                   }
                   else if(takeInput==0){
                   loop=false;
                     scanner = new Scanner(System.in);
                     }
                   else{
                   
                  System.out.println("Enter valid number");
                  loop = false;
                  scanner = new Scanner(System.in);
                   }
               }
               else{
                  System.out.println("Enter valid number");
                  loop=false;
                  scanner = new Scanner(System.in);
               }
            }
            }
            else if (input.equals("EQUIP")){
                int i = 0;
               for(Item a:player.getItems()){
                  i++;
                  System.out.println(i+". "+ a);
               }
               boolean loop = true;
               int increment = 0;
            while(loop){   
               //String takeInput = scanner.nextString();
               if(scanner.hasNextInt()){
                  int takeInput = scanner.nextInt();
                  if(takeInput > 0&&takeInput<=player.getItems().size()){
                     Item temp = player.getItems().get(takeInput-1);
                     temp.setItemValues();
                     
                     if(temp.getCanEquipBody()||temp.getCanEquipHand()){
                     if(temp.getCanEquipHand()&&player.getHand()!=null){
                        System.out.println("Unequip item first.");
                  scanner = new Scanner(System.in);
                        break;
                     }
                     if(temp.getCanEquipBody()&&player.getBody()!=null){
                        System.out.println("Unequip item first.");
                  scanner = new Scanner(System.in);
                        break;
                     }
                        player.removeItemFromInventory(temp);
                        player.equip(temp);
                        loop = false;
                        if(player.getHand()!=null)
                        System.out.println("Holding: "+player.getHand());
                        if(player.getBody()!=null)
                        System.out.println("Wearing: "+player.getBody());
                        if(temp.getAttack()!=0)
                        player.setAttack(temp.getAttack());
                       // System.out.println(player.getAttack());
                        if(temp.getAC()!=0)
                        player.setAC(temp.getAC());
                        if(temp.getDamage()!=0)
                        player.setDamage(temp.getDamage());
                          }
                     else
                     System.out.println("Invalid item.");
                     scanner = new Scanner(System.in);
                     
                   }
                   else if(takeInput==0){
                   loop=false;
                     scanner = new Scanner(System.in);
                     }
                   else{
                   
                  System.out.println("Enter valid number");
                  loop = false;
                  scanner = new Scanner(System.in);
                   }
               }
               else{
                  System.out.println("Enter valid number");
                  loop=false;
                  scanner = new Scanner(System.in);
               }
            }
            }
            else if(input.equals("DROP")){
                int i = 0;
               for(Item a:player.getItems()){
                  i++;
                  System.out.println(i+". "+ a);
               }
               boolean loop = true;
               int increment = 0;
            while(loop){   
               //String takeInput = scanner.nextString();
               if(scanner.hasNextInt()){
                  int takeInput = scanner.nextInt();
                  if(takeInput > 0&&takeInput<=player.getItems().size()){
                     Item temp = player.getItems().get(takeInput-1);
                     player.removeItemFromInventory(temp);
                     currentRoom.addItem(temp);
                     loop = false;
                     scanner = new Scanner(System.in);
                     
                   }
                   else if(takeInput==0){
                   loop=false;
                     scanner = new Scanner(System.in);
                     }
                   else{
                   
                  System.out.println("Enter valid number");
                  loop = false;
                  scanner = new Scanner(System.in);
                   }
               }
               else{
                  System.out.println("Enter valid number");
                  loop=false;
                  scanner = new Scanner(System.in);
               }
            }
            }
            else if(input.equals("PLAYER STATS")){
               player.printCombatValues(); 
            }

            // TODO: get the player movement working correctly. It should NOT let the player
            // move beyond the boundaries of the map, and provide the user with descriptions
            // of what is happening. You'll have to change the if/else/if statements here to 
            // do this.
            else if (input.startsWith("MOVE ")) {
               String direction = input.substring(5);
               if (direction.equals("UP")&&player.getY()+1<dungeonMap.getNumRows()){
                  player.moveY(1);
               } else if (direction.equals("DOWN")&&player.getY()>0) {
                  player.moveY(-1);
               } else if (direction.equals("LEFT")&&player.getX()>0) {    
                  player.moveX(-1);
               } else if (direction.equals("RIGHT")&&player.getX()+1<dungeonMap.getNumCols()) {
                  player.moveX(1);
               } else {
                  System.out.println("You're trying to move in an invalid direction. Please choose UP, DOWN, LEFT or RIGHT");
               }
               System.out.print("Player position: "+player.getX()+", ");
               System.out.println(player.getY());  
               int y = player.getY();
               int x = player.getX();
               currentRoom=dungeonMap.getRoom(y,x);
               System.out.println(currentRoom);
            }
         // TODO: display a message to the user telling them their current coordinates every time they move
         
         
         
         // Combat
            while (combatLoop){
               System.out.print("Enter command: ");
               String combatInput = scanner.nextLine().toUpperCase();
               if(combatInput.equals("ATTACK")){
                  int i = (int)(Math.random()*20)+1+player.getAttack();
                  int a = (int)(Math.random()*20)+1;
                  if(currentFight.getAC()<i&&currentFight.getMonsterType()!="Wraith"){
                     currentFight.damageMonster(player.getDamage());
                     System.out.println("You hit the "+currentFight.getMonsterType()+" for "+player.getDamage() +" damage.");
                  }
                  else if(currentFight.getAC()>i&&currentFight.getMonsterType()!="Wraith")
                  System.out.println("You missed");
                  
                  else if(currentFight.getMonsterType()=="Wraith"){
                    if(player.getHand().getItemType()!="Silver Sword")
                    System.out.println("Find a silver weapon.");
                    else if(player.getHand().getItemType()=="Silver Sword")
                    currentFight.damageMonster(player.getDamage());
                  }
                  if(a + (int)(Math.random()*5)>player.getAC()){
                     player.damage(currentFight.getDamage());
                     System.out.println("The "+currentFight.getMonsterType()+" hits you for "+currentFight.getDamage() +" damage.");
                  }
                  else
                  System.out.println("The "+currentFight.getMonsterType()+ " missed you.");
                  if(currentFight.getHealth()<0)
                  currentFight.setHealth(0);
                  if(player.getHealth()<0)
                  player.setHealth(0);
                  System.out.print("Current Health Values:");
                  currentFight.printCombatValues();
                  player.printCombatValues();
                  scanner = new Scanner(System.in);
               }
               
               else if(combatInput.equals("RUN")){
                 scanner = new Scanner(System.in);
               combatLoop=false;
               }
               if(player.getHealth()<=0){
                  System.out.println("You died.");
                  combatLoop= false;
                  exitGame=true;
               }
               if(currentFight.getHealth()<=0){
                  combatLoop = false;
                  currentRoom.remove(currentFight);
                  System.out.println("the "+currentFight.getMonsterType() + " died");
               }
            }
       }
   }
}