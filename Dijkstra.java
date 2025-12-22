package GraphImplementation;

import java.util.*;

public class Dijkstra {
    private final Map<Integer, Integer> distances = new HashMap<>();
    private final Map<Integer, Integer> previous = new HashMap<>();
    private final PriorityQueue<int[]> queue = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
    private final Set<Integer> visited = new HashSet<>();
    private final Graph graph;

    public Dijkstra(Graph graph) {
        this.graph = graph;
    }

    public void compute(int startId, int criteria) {
        distances.clear();
        previous.clear();
        queue.clear();
        visited.clear();

        graph.getStops().keySet().forEach(id -> distances.put(id, Integer.MAX_VALUE));
        distances.put(startId, 0);
        queue.add(new int[]{0, startId});

        while (!queue.isEmpty()) {
            int[] current = queue.poll();
            int u = current[1];
            if (!visited.add(u)) continue;

            for (Edge edge : graph.getNeighbors(u)) {
                int v = edge.getDestination().getStopId();
                if (visited.contains(v)) continue;

                int weight = (criteria == 1) ? 1 : edge.getDistance();
                int newDist = distances.get(u) + weight;

                if (newDist < distances.get(v)) {
                    distances.put(v, newDist);
                    previous.put(v, u);
                    queue.add(new int[]{newDist, v});
                }
            }
        }
    }

    public List<Integer> getPath(int destId) {
        LinkedList<Integer> path = new LinkedList<>();
        if (distances.getOrDefault(destId, Integer.MAX_VALUE) == Integer.MAX_VALUE) return path;
        for (Integer at = destId; at != null; at = previous.get(at)) path.addFirst(at);
        return path;
    }

    public int calculateTotalDistance(List<Integer> path) {
        int total = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            int u = path.get(i), v = path.get(i + 1);
            for (Edge e : graph.getNeighbors(u)) {
                if (e.getDestination().getStopId() == v) {
                    total += e.getDistance();
                    break;
                }
            }
        }
        return total;
    }

    public Set<Integer> getUsedLines(List<Integer> path) {
        Set<Integer> lines = new LinkedHashSet<>();
        if (path.size() < 2) return lines;

        int currentLine = -1;

        for (int i = 0; i < path.size() - 1; i++) {
            int u = path.get(i);
            int v = path.get(i + 1);

            List<Integer> possible = new ArrayList<>();
            for (Edge e : graph.getNeighbors(u)) {
                if (e.getDestination().getStopId() == v) {
                    possible.add(e.getLineId());
                }
            }

            if (currentLine != -1 && possible.contains(currentLine)) {
                continue;
            }
            int bestLine = possible.get(0);

            if (i + 2 < path.size()) {
                int nextStop = path.get(i + 2);
                List<Integer> nextStepLines = new ArrayList<>();
                for (Edge e : graph.getNeighbors(v)) {
                    if (e.getDestination().getStopId() == nextStop) {
                        nextStepLines.add(e.getLineId());
                    }
                }

                for (int line : possible) {
                    if (nextStepLines.contains(line)) {
                        bestLine = line;
                        break;
                    }
                }
            }

            currentLine = bestLine;
            lines.add(currentLine);
        }
        return lines;
    }
}
