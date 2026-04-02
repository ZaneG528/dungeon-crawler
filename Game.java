import java.util.Scanner;

public class Game {   
   public static void main(String[] args) {
      boolean exitGame = false;
      Room currentRoom = new Room();
      Game game = new Game();
      Map dungeonMap = new Map(2, 2);
            
      Scanner scanner = new Scanner(System.in);
      
      // TODO: Create a Map which populates each element of the grid with a Room
      // that contains a random assortment of Monsters and Items

      //Player player = new Player(100,"Ojer", dungeonMap.ranRow(), dungeonMap.ranCol());
      Player player = new Player(100,"Ojer", 0, 0);
      currentRoom=dungeonMap.getRoom(player.getY(),player.getX());
      // TODO: Create a Player at a random location in the Map
      // HINT: Generate random row/column values using Math.random()
      // and pass them into the Player constructor
            
            
      while (exitGame != true) {
            System.out.print("Enter command: ");
            String input = scanner.nextLine().toUpperCase();
                        
            if (input.equals("EXIT")) {
                System.out.println("Exiting game. Goodbye!");
                exitGame = true;
            }
            else if (input.equals("LOOK") || input.equals("SEARCH")) {
               System.out.println(currentRoom);
               System.out.print("Player position: "+player.getX()+", ");
               System.out.println(player.getY());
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
                   else if(takeInput==0)
                   loop=false;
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
               for(Item a:inventory.getItems()){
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
                   else if(takeInput==0)
                   loop=false;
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
       }
   }
}