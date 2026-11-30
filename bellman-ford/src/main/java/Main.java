public class Main {

    public static void main(String[] args) {
        int numVertices = 5;
        int[][] edges = {
                {0, 1, -1},
                {0, 2, 4},
                {1, 2, 3},
                {1, 3, 2},
                {1, 4, 2},
                {3, 2, 5},
                {3, 1, 1},
                {4, 3, -3}
        };
        int src = 0;

        try {
            int[] distances = BellmanFord.shortestPaths(numVertices, edges, src);

            System.out.println("Кратчайшие расстояния от вершины " + src + ":");
            for (int i = 0; i < numVertices; i++) {
                if (distances[i] == Integer.MAX_VALUE) {
                    System.out.printf("Вершина %d: недостижима%n", i);
                } else {
                    System.out.printf("Вершина %d: %d%n", i, distances[i]);
                }
            }
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}