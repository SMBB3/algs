import java.util.*;

public class GraphAlgorithms {

    public static int[] greedyColoring(int numVertices, List<List<Integer>> adjList) {
        int[] colors = new int[numVertices];
        Arrays.fill(colors, -1);

        boolean[] available = new boolean[numVertices];

        colors[0] = 0;

        for (int u = 1; u < numVertices; u++) {
            Arrays.fill(available, true);

            for (int neighbor : adjList.get(u)) {
                if (colors[neighbor] != -1) {
                    available[colors[neighbor]] = false;
                }
            }

            int color = 0;
            while (!available[color]) {
                color++;
            }
            colors[u] = color;
        }

        return colors;
    }

    public static List<Integer> greedyMaxClique(int numVertices, List<List<Integer>> adjList) {
        boolean[][] adjMatrix = new boolean[numVertices][numVertices];
        int[] degree = new int[numVertices];

        for (int u = 0; u < numVertices; u++) {
            for (int v : adjList.get(u)) {
                adjMatrix[u][v] = true;
                degree[u]++;
            }
        }

        Integer[] vertices = new Integer[numVertices];
        for (int i = 0; i < numVertices; i++) {
            vertices[i] = i;
        }
        Arrays.sort(vertices, (a, b) -> degree[b] - degree[a]);

        List<Integer> clique = new ArrayList<>();
        clique.add(vertices[0]);

        for (int i = 1; i < numVertices; i++) {
            int v = vertices[i];
            boolean canAdd = true;

            for (int u : clique) {
                if (!adjMatrix[u][v]) {
                    canAdd = false;
                    break;
                }
            }

            if (canAdd) {
                clique.add(v);
            }
        }

        return clique;
    }
}