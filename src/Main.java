import java.util.*;

public class Main {
    public static void main(String[] args) {
        // --- ДАННЫЕ ДЛЯ DFS/BFS ---
        Map<String, List<String>> adj = new LinkedHashMap<>();
        adj.put("A", Arrays.asList("C", "B", "D"));
        adj.put("B", Arrays.asList("A", "C", "E", "G"));
        adj.put("C", Arrays.asList("A", "B", "D"));
        adj.put("D", Arrays.asList("C", "A"));
        adj.put("E", Arrays.asList("G", "F", "B"));
        adj.put("F", Arrays.asList("G", "E"));
        adj.put("G", Arrays.asList("F", "B"));

        System.out.println("DFS traversal order: " + getDFS(adj, "A"));
        System.out.println("BFS traversal order: " + getBFS(adj, "A"));
        System.out.println();

        // --- ДАННЫЕ ДЛЯ DIJKSTRA ---
        String[] cities = {"Edinburgh", "Stirling", "Perth", "Glasgow", "Dundee"};
        int INF = 1000000;
        int[][] matrix = {
                {0, 50, 100, 70, INF},
                {50, 0, 40, 50, INF},
                {100, 40, 0, INF, 60},
                {70, 50, INF, 0, INF},
                {INF, INF, 60, INF, 0}
        };

        runDijkstra(matrix, cities, 0, 4);
    }

    private static List<String> getDFS(Map<String, List<String>> adj, String start) {
        List<String> order = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        dfsRecursive(start, adj, visited, order);
        return order;
    }

    private static void dfsRecursive(String v, Map<String, List<String>> adj, Set<String> visited, List<String> order) {
        visited.add(v);
        order.add(v);
        for (String neighbor : adj.get(v)) {
            if (!visited.contains(neighbor)) dfsRecursive(neighbor, adj, visited, order);
        }
    }

    private static List<String> getBFS(Map<String, List<String>> adj, String start) {
        List<String> order = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        while (!queue.isEmpty()) {
            String v = queue.poll();
            order.add(v);
            for (String neighbor : adj.get(v)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return order;
    }

    private static void runDijkstra(int[][] matrix, String[] cities, int start, int end) {
        int n = cities.length;
        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, 1000000);
        Arrays.fill(prev, -1);
        dist[start] = 0;

        for (int i = 0; i < n; i++) {
            int u = -1;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && (u == -1 || dist[j] < dist[u])) u = j;
            }
            if (dist[u] == 1000000) break;
            visited[u] = true;

            for (int v = 0; v < n; v++) {
                if (matrix[u][v] != 1000000 && dist[u] + matrix[u][v] < dist[v]) {
                    dist[v] = dist[u] + matrix[u][v];
                    prev[v] = u;
                }
            }
        }

        List<String> path = new ArrayList<>();
        for (int at = end; at != -1; at = prev[at]) path.add(cities[at]);
        Collections.reverse(path);

        System.out.println("Shortest path: " + String.join(" -> ", path));
        System.out.println("Total distance: " + dist[end]);
    }
}