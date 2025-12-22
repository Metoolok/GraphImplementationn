package GraphImplementation;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Graph graph = new Graph();
        FileParser parser = new FileParser();
        Scanner input = new Scanner(System.in);

        System.out.println("Loading data...");
        parser.loadStops("Stop.txt", graph);
        parser.loadLines("Line.txt");
        parser.loadDistances("Distance.txt");
        parser.loadTrips("Trip.txt", graph);
        System.out.println("Data loaded.\n");

        System.out.print("Enter origin stop ID: ");
        int originId = input.nextInt();
        while (graph.getStop(originId) == null) {
            System.out.print("Invalid ID! Enter a valid origin stop ID: ");
            originId = input.nextInt();
        }

        System.out.print("Enter destination stop ID: ");
        int destId = input.nextInt();
        while (graph.getStop(destId) == null) {
            System.out.print("Invalid ID! Enter a valid destination stop ID: ");
            destId = input.nextInt();
        }

        System.out.print("Choose criteria (1 = fewest stops, 2 = shortest distance): ");
        int criteria = input.nextInt();
        while (criteria != 1 && criteria != 2) {
            System.out.print("Invalid choice! Enter 1 or 2: ");
            criteria = input.nextInt();
        }

        Dijkstra dijkstra = new Dijkstra(graph);
        dijkstra.compute(originId, criteria);
        List<Integer> path = dijkstra.getPath(destId);

        if (path.isEmpty()) {
            System.out.println("No path found between the selected stops.");
            return;
        }

        Stop origin = graph.getStop(originId);
        Stop dest = graph.getStop(destId);

        System.out.println("\nOrigin: " + origin.getName() + " (" + originId + ")");
        System.out.println("Destination: " + dest.getName() + " (" + destId + ")");
        System.out.print("Path: ");

        for (int i = 0; i < path.size(); i++) {
            Stop stop = graph.getStop(path.get(i));
            System.out.print(stop.getStopId() + "(" + stop.getName() + ")");
            if (i < path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();

        int totalDist = dijkstra.calculateTotalDistance(path);
        Set<Integer> lineIds = dijkstra.getUsedLines(path);

        List<Integer> lineNos = new ArrayList<>();
        for (int id : lineIds)
            parser.getLines().stream()
                    .filter(l -> l.getLineId() == id)
                    .findFirst()
                    .ifPresent(l -> lineNos.add(l.getLineNo()));

        int transfers = Math.max(0, lineIds.size() - 1);

        System.out.println("Total Distance: " + totalDist + " meters");
        System.out.println("Lines Used: " + lineNos.toString().replace("[", "").replace("]", ""));
        System.out.println("Transfers: " + transfers);
    }
}
