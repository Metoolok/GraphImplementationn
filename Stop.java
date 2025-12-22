package GraphImplementation;

public class Stop {
   int stopId;
   String name;
   double x,y;

   public Stop(int stopId,
    String name,
    double x ,double y){
        this.stopId = stopId;
        this.name = name;
        this.x = x;
        this.y = y;
   }
   public int getStopId(){
        return stopId;
   }
   public String getName(){
        return name;
   }
   public double getX(){
        return x;
   }
   public double getY(){
        return y;
   }
    @Override
    public String toString() {
       return stopId+ " "  +name.toString();
    }
}
