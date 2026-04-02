public class abc{
   public static void main(String[] args){
         Map map = new Map(5,6);
         Player a = new Player(100,"Jim",0,0);
         System.out.println(a.look(map));
         a.moveTo(1,2);
         System.out.println(a.look(map));
         a.moveTo(0,0);
         System.out.println(a.look(map));
   }
}