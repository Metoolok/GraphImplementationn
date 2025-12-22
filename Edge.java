package GraphImplementation;

public class Edge {
     public Stop origin;
     private  Stop destination;
     private int distance;
      private int lineId;

     public Edge(Stop origin, Stop destination, int distance, int lineId) {
         this.origin = origin;
         this.destination = destination;
         this.distance = distance;
         this.lineId = lineId;
     }
     public Stop getOrigin() {
         return origin;
     }
     public Stop getDestination() {
         return destination;
     }
     public int getDistance() {
         return distance;
     }
     public int getLineId() {
         return lineId;
     }
     @Override
     public String toString() {
         return origin.getStopId() + "(" + origin.getName() + ") -> " +
                 destination.getStopId() + "(" + destination.getName() + ") " +
                 "[" + distance + "m, Line " + lineId + "]";
     }
}
