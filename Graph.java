package GraphImplementation;

import java.util.*;

public class Graph {
    private final Map<Integer, Stop> stops = new HashMap<>();
    private final Map<Integer, List<Edge>> edges = new HashMap<>();

    public void addStop(Stop stop) {
        stops.putIfAbsent(stop.getStopId(), stop);
        edges.putIfAbsent(stop.getStopId(), new ArrayList<>());
    }

    public void addEdge(Stop from, Stop to, int distance, int lineId) {
        edges.computeIfAbsent(from.getStopId(), k -> new ArrayList<>())
                .add(new Edge(from, to, distance, lineId));
    }

    public Stop getStop(int id) {
        return stops.get(id);
    }

    public List<Edge> getNeighbors(int id) {
        return edges.getOrDefault(id, Collections.emptyList());
    }

    public void printGraph() {
        edges.forEach((id, list) -> {
            System.out.println("From " + id + " (" + stops.get(id).getName() + "):");
            list.forEach(e -> System.out.println("   " + e));
        });
    }

    public Map<Integer, Stop> getStops() {
        return stops;
    }

    public Map<Integer, List<Edge>> getAdjacencyList() {
        return edges;
    }
}

