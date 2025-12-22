package GraphImplementation;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class FileParser {
    private Map<String, Integer> distances = new HashMap<>();
    private List<Line> lines = new ArrayList<>();

    private static class TripEntry implements Comparable<TripEntry> {
        int order;
        int stopId;

        public TripEntry(int order, int stopId) {
            this.order = order;
            this.stopId = stopId;
        }
        @Override
        public int compareTo(TripEntry other) {
            return Integer.compare(this.order, other.order);
        }
    }
    public void loadStops(String filePath, Graph graph) {
        try {
            List<String> linesList = Files.readAllLines(Paths.get(filePath));
            for (String line : linesList) {
                line = line.trim();
                if (line.isEmpty() || !Character.isDigit(line.charAt(0))) {
                    continue;
                }

                String[] parts = line.split(";");
                if (parts.length >= 4) {
                    int stopId = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    double x = Double.parseDouble(parts[2].replace(",", "."));
                    double y = Double.parseDouble(parts[3].replace(",", "."));

                    Stop stop = new Stop(stopId, name, x, y);
                    graph.addStop(stop);
                }
            }
            System.out.println("Stops loaded successfully.");
        } catch (IOException e) {
            System.out.println("Failed to read stops file: " + e.getMessage());
        }
    }

    public void loadLines(String filePath) {
        try {
            List<String> linesList = Files.readAllLines(Paths.get(filePath));
            for (String line : linesList) {
                line = line.trim();
                if (line.isEmpty() || !Character.isDigit(line.charAt(0))) {
                    continue;
                }

                String[] parts = line.split(";");
                if (parts.length >= 3) { // Format: LineId;LineNo;Name
                    int lineId = Integer.parseInt(parts[0]);
                    int lineNo = Integer.parseInt(parts[1]);
                    String name = parts[2];
                    Line l = new Line(lineId, lineNo, name);
                    lines.add(l);
                }
            }
            System.out.println("Lines loaded successfully.");
        } catch (IOException e) {
            System.out.println("Failed to read lines file: " + e.getMessage());
        }
    }
    public void loadDistances(String filePath) {
        try {
            List<String> linesList = Files.readAllLines(Paths.get(filePath));
            for (String line : linesList) {
                line = line.trim();
                if (line.isEmpty() || !Character.isDigit(line.charAt(0))) {
                    continue;
                }

                String[] parts = line.split(";");
                if (parts.length >= 3) {
                    int origin = Integer.parseInt(parts[0]);
                    int dest = Integer.parseInt(parts[1]);
                    int distance = Integer.parseInt(parts[2]);

                    distances.put(origin + "-" + dest, distance);
                    distances.put(dest + "-" + origin, distance);
                }
            }
            System.out.println("Distances loaded successfully.");
        } catch (IOException e) {
            System.out.println("Failed to read distances file: " + e.getMessage());
        }
    }
    public void loadTrips(String filePath, Graph graph) {
        try {
            List<String> linesList = Files.readAllLines(Paths.get(filePath));

            Map<String, List<TripEntry>> rawTrips = new HashMap<>();

            for (String line : linesList) {
                line = line.trim();
                if (line.isEmpty() || !Character.isDigit(line.charAt(0))) {
                    continue;
                }

                String[] parts = line.split(";");
                if (parts.length >= 4) {
                    int lineId = Integer.parseInt(parts[0]);
                    int direction = Integer.parseInt(parts[1]);
                    int order = Integer.parseInt(parts[2]);
                    int stopId = Integer.parseInt(parts[3]);
                    String key = lineId + "-" + direction;
                    rawTrips.putIfAbsent(key, new ArrayList<>());

                    rawTrips.get(key).add(new TripEntry(order, stopId));
                }
            }
            for (Map.Entry<String, List<TripEntry>> entry : rawTrips.entrySet()) {
                String key = entry.getKey();
                int lineId = Integer.parseInt(key.split("-")[0]);
                List<TripEntry> sequence = entry.getValue();
                Collections.sort(sequence);

                for (int i = 0; i < sequence.size() - 1; i++) {
                    int fromStopId = sequence.get(i).stopId;
                    int toStopId = sequence.get(i + 1).stopId;

                    Stop origin = graph.getStop(fromStopId);
                    Stop destination = graph.getStop(toStopId);

                    int dist = distances.getOrDefault(fromStopId + "-" + toStopId, 0);

                    if (dist == 0) {
                    }

                    if (origin != null && destination != null) {
                        graph.addEdge(origin, destination, dist, lineId);
                    }
                }
            }
            System.out.println("Trips loaded and graph constructed successfully.");

        } catch (IOException e) {
            System.out.println("Failed to read trips file: " + e.getMessage());
        }
    }
    public List<Line> getLines() {
        return lines;
    }
    public Map<String, Integer> getDistances() {
        return distances;
    }
}