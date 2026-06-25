import java.util.LinkedList;
import java.util.Queue;

public class DepartmentGraph {
    private static final int INF = 99999;
    private static final int V = 6;
    
    // Adjacency matrix for the graph (0 means no connection, INF for routing algorithms)
    // We will use 0 for self, non-zero for distance. INF means disconnected for shortest path.
    private static final int[][] graph = {
        {  0, 10, 15, INF, INF, INF},
        { 10,  0, INF, 12, INF, INF},
        { 15, INF,  0, INF, 10, INF},
        {INF, 12, INF,  0,  2,  1},
        {INF, INF, 10,  2,  0,  5},
        {INF, INF, INF,  1,  5,  0}
    };

    public static void bfs(int startNode) {
        if (startNode < 0 || startNode >= V) {
            System.out.println("Invalid start node.");
            return;
        }
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        
        visited[startNode] = true;
        queue.add(startNode);
        
        System.out.print("BFS Traversal: ");
        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");
            
            for (int i = 0; i < V; i++) {
                if (graph[current][i] != 0 && graph[current][i] != INF && !visited[i]) {
                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
        System.out.println();
    }

    public static void dfs(int startNode) {
        if (startNode < 0 || startNode >= V) {
            System.out.println("Invalid start node.");
            return;
        }
        boolean[] visited = new boolean[V];
        System.out.print("DFS Traversal: ");
        dfsUtil(startNode, visited);
        System.out.println();
    }

    private static void dfsUtil(int v, boolean[] visited) {
        visited[v] = true;
        System.out.print(v + " ");
        
        for (int i = 0; i < V; i++) {
            if (graph[v][i] != 0 && graph[v][i] != INF && !visited[i]) {
                dfsUtil(i, visited);
            }
        }
    }

    public static void primMST(int startNode) {
        if (startNode < 0 || startNode >= V) {
            System.out.println("Invalid start node.");
            return;
        }
        int[] parent = new int[V];
        int[] key = new int[V];
        boolean[] mstSet = new boolean[V];

        for (int i = 0; i < V; i++) {
            key[i] = INF;
            mstSet[i] = false;
        }

        key[startNode] = 0;
        parent[startNode] = -1;

        for (int count = 0; count < V - 1; count++) {
            int u = minKey(key, mstSet);
            mstSet[u] = true;

            for (int v = 0; v < V; v++) {
                if (graph[u][v] != 0 && graph[u][v] != INF && !mstSet[v] && graph[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = graph[u][v];
                }
            }
        }

        System.out.println("Minimum Communication Network (MST starting from " + startNode + "):");
        System.out.println("Edge \tWeight");
        for (int i = 0; i < V; i++) {
            if (i != startNode && parent[i] != -1) {
                System.out.println(parent[i] + " - " + i + "\t" + graph[i][parent[i]]);
            }
        }
    }

    private static int minKey(int[] key, boolean[] mstSet) {
        int min = INF, min_index = -1;
        for (int v = 0; v < V; v++) {
            if (!mstSet[v] && key[v] < min) {
                min = key[v];
                min_index = v;
            }
        }
        return min_index;
    }

    public static void dijkstra(int startNode) {
        if (startNode < 0 || startNode >= V) {
            System.out.println("Invalid start node.");
            return;
        }
        int[] dist = new int[V];
        boolean[] sptSet = new boolean[V];

        for (int i = 0; i < V; i++) {
            dist[i] = INF;
            sptSet[i] = false;
        }

        dist[startNode] = 0;

        for (int count = 0; count < V - 1; count++) {
            int u = minKey(dist, sptSet);
            sptSet[u] = true;

            for (int v = 0; v < V; v++) {
                if (!sptSet[v] && graph[u][v] != 0 && graph[u][v] != INF && dist[u] != INF && dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        System.out.println("Dijkstra Route from start point " + startNode + ":");
        System.out.println("Node \t Distance from Source");
        for (int i = 0; i < V; i++) {
            System.out.println(i + " \t\t " + (dist[i] == INF ? "INF" : dist[i]));
        }
    }

    public static void bellmanFord(int startNode) {
        if (startNode < 0 || startNode >= V) {
            System.out.println("Invalid start node.");
            return;
        }
        int[] dist = new int[V];
        for (int i = 0; i < V; i++) dist[i] = INF;
        dist[startNode] = 0;

        for (int i = 1; i < V; ++i) {
            for (int u = 0; u < V; u++) {
                for (int v = 0; v < V; v++) {
                    if (graph[u][v] != 0 && graph[u][v] != INF && dist[u] != INF && dist[u] + graph[u][v] < dist[v]) {
                        dist[v] = dist[u] + graph[u][v];
                    }
                }
            }
        }

        System.out.println("Bellman Ford Route from start point " + startNode + ":");
        System.out.println("Node \t Distance from Source");
        for (int i = 0; i < V; i++) {
            System.out.println(i + " \t\t " + (dist[i] == INF ? "INF" : dist[i]));
        }
    }

    public static void floydWarshall(int startNode) {
        if (startNode < 0 || startNode >= V) {
            System.out.println("Invalid start node.");
            return;
        }
        int[][] dist = new int[V][V];
        
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                dist[i][j] = graph[i][j];
            }
        }

        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] != INF && dist[k][j] != INF && dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        System.out.println("Floyd Warshall Analysis (All-pairs shortest paths from node " + startNode + "):");
        System.out.println("Destination \t Distance from Node " + startNode);
        for (int i = 0; i < V; i++) {
            System.out.println(i + " \t\t " + (dist[startNode][i] == INF ? "INF" : dist[startNode][i]));
        }
    }
}
