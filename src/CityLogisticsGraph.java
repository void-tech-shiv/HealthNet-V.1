import java.util.*;

public class CityLogisticsGraph {
    private static final int INF = 99999;
    private List<String> cities = new ArrayList<>();
    private Map<String, Integer> cityIndexMap = new HashMap<>();
    private int[][] adjMatrix;
    private int V;

    static class Edge implements Comparable<Edge> {
        int src, dest, weight;
        public Edge(int src, int dest, int weight) {
            this.src = src; this.dest = dest; this.weight = weight;
        }
        public int compareTo(Edge compareEdge) {
            return this.weight - compareEdge.weight;
        }
    }

    public void initialize(List<Patient> patients) {
        if (patients == null) return;
        
        Set<String> uniqueCities = new HashSet<>();
        for (Patient p : patients) {
            if (p.city != null && !p.city.isEmpty()) {
                uniqueCities.add(p.city);
            }
        }
        
        cities.addAll(uniqueCities);
        Collections.sort(cities);
        V = cities.size();
        
        adjMatrix = new int[V][V];
        Random rand = new Random(42); // Seed for reproducible graph
        
        for (int i = 0; i < V; i++) {
            cityIndexMap.put(cities.get(i), i);
            for (int j = i; j < V; j++) {
                if (i == j) {
                    adjMatrix[i][j] = 0;
                } else {
                    int dist = 10 + rand.nextInt(100); // Distance between 10 and 109
                    adjMatrix[i][j] = dist;
                    adjMatrix[j][i] = dist;
                }
            }
        }
        System.out.println("City Logistics Network initialized with " + V + " cities.");
    }

    public void printCities() {
        System.out.println("Available Cities:");
        for (int i = 0; i < V; i++) {
            System.out.println(i + ". " + cities.get(i));
        }
    }

    private int getCityIndex(String cityName) {
        if (cityName.matches("\\d+")) {
            int idx = Integer.parseInt(cityName);
            if (idx >= 0 && idx < V) return idx;
        } else if (cityIndexMap.containsKey(cityName)) {
            return cityIndexMap.get(cityName);
        }
        return -1;
    }

    public void dijkstra(String startCity) {
        int startNode = getCityIndex(startCity);
        if (startNode == -1) { System.out.println("Invalid city."); return; }

        int[] dist = new int[V];
        boolean[] sptSet = new boolean[V];
        Arrays.fill(dist, INF);
        dist[startNode] = 0;

        for (int count = 0; count < V - 1; count++) {
            int u = -1, min = INF;
            for (int v = 0; v < V; v++) {
                if (!sptSet[v] && dist[v] <= min) {
                    min = dist[v];
                    u = v;
                }
            }
            sptSet[u] = true;
            for (int v = 0; v < V; v++) {
                if (!sptSet[v] && adjMatrix[u][v] != 0 && dist[u] != INF && dist[u] + adjMatrix[u][v] < dist[v]) {
                    dist[v] = dist[u] + adjMatrix[u][v];
                }
            }
        }
        
        System.out.println("--- Dijkstra Shortest Ambulance Route from " + cities.get(startNode) + " ---");
        for (int i = 0; i < V; i++) {
            System.out.println("To " + cities.get(i) + ": " + dist[i] + " km");
        }
    }

    public void bellmanFord(String startCity) {
        int startNode = getCityIndex(startCity);
        if (startNode == -1) { System.out.println("Invalid city."); return; }

        int[] dist = new int[V];
        Arrays.fill(dist, INF);
        dist[startNode] = 0;

        for (int i = 1; i < V; i++) {
            for (int u = 0; u < V; u++) {
                for (int v = 0; v < V; v++) {
                    if (adjMatrix[u][v] != 0 && dist[u] != INF && dist[u] + adjMatrix[u][v] < dist[v]) {
                        dist[v] = dist[u] + adjMatrix[u][v];
                    }
                }
            }
        }

        System.out.println("--- Bellman-Ford Shortest Ambulance Route from " + cities.get(startNode) + " ---");
        for (int i = 0; i < V; i++) {
            System.out.println("To " + cities.get(i) + ": " + dist[i] + " km");
        }
    }

    public void kruskalMST() {
        if (V == 0) return;
        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            for (int j = i + 1; j < V; j++) {
                if (adjMatrix[i][j] != 0 && adjMatrix[i][j] != INF) {
                    edges.add(new Edge(i, j, adjMatrix[i][j]));
                }
            }
        }
        Collections.sort(edges);

        int[] parent = new int[V];
        for (int i = 0; i < V; i++) parent[i] = i;

        int cost = 0;
        System.out.println("--- Kruskal's Logistics Supply Network (MST) ---");
        for (Edge e : edges) {
            int rootSrc = find(parent, e.src);
            int rootDest = find(parent, e.dest);
            if (rootSrc != rootDest) {
                System.out.println(cities.get(e.src) + " - " + cities.get(e.dest) + " : " + e.weight + " km");
                cost += e.weight;
                union(parent, rootSrc, rootDest);
            }
        }
        System.out.println("Total Network Cost: " + cost + " km");
    }

    private int find(int[] parent, int i) {
        if (parent[i] == i) return i;
        return find(parent, parent[i]);
    }

    private void union(int[] parent, int x, int y) {
        int xroot = find(parent, x);
        int yroot = find(parent, y);
        parent[xroot] = yroot;
    }

    public void primMST() {
        if (V == 0) return;
        int[] parent = new int[V];
        int[] key = new int[V];
        boolean[] mstSet = new boolean[V];
        
        Arrays.fill(key, INF);
        key[0] = 0;
        parent[0] = -1;

        for (int count = 0; count < V - 1; count++) {
            int u = -1, min = INF;
            for (int v = 0; v < V; v++) {
                if (!mstSet[v] && key[v] < min) {
                    min = key[v];
                    u = v;
                }
            }
            mstSet[u] = true;
            for (int v = 0; v < V; v++) {
                if (adjMatrix[u][v] != 0 && !mstSet[v] && adjMatrix[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = adjMatrix[u][v];
                }
            }
        }

        System.out.println("--- Prim's Logistics Supply Network (MST) ---");
        int cost = 0;
        for (int i = 1; i < V; i++) {
            System.out.println(cities.get(parent[i]) + " - " + cities.get(i) + " : " + adjMatrix[i][parent[i]] + " km");
            cost += adjMatrix[i][parent[i]];
        }
        System.out.println("Total Network Cost: " + cost + " km");
    }

    public void floydWarshall() {
        if (V == 0) return;
        int[][] dist = new int[V][V];
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) dist[i][j] = adjMatrix[i][j];
        }

        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        System.out.println("--- Floyd-Warshall All-Pairs Distances ---");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (i != j) {
                    System.out.println(cities.get(i) + " to " + cities.get(j) + ": " + dist[i][j] + " km");
                }
            }
            System.out.println();
        }
    }
}
