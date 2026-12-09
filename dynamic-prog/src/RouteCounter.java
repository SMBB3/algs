import java.util.*;

public class RouteCounter {

    // Класс для представления ориентированного графа
    static class Graph {
        private final int vertices;
        private final List<List<Integer>> adjList;

        public Graph(int vertices) {
            this.vertices = vertices;
            this.adjList = new ArrayList<>(vertices);
            for (int i = 0; i < vertices; i++) {
                adjList.add(new ArrayList<>());
            }
        }

        // Добавление направленного ребра
        public void addEdge(int from, int to) {
            adjList.get(from).add(to);
        }

        // Топологическая сортировка (DFS)
        private void topologicalSortUtil(int v, boolean[] visited, Stack<Integer> stack) {
            visited[v] = true;
            for (Integer i : adjList.get(v)) {
                if (!visited[i]) {
                    topologicalSortUtil(i, visited, stack);
                }
            }
            stack.push(v);
        }

        // Подсчет количества путей из source в target
        public int countPaths(int source, int target) {
            Stack<Integer> stack = new Stack<>();
            boolean[] visited = new boolean[vertices];

            // Заполняем стек топологически отсортированными вершинами
            for (int i = 0; i < vertices; i++) {
                if (!visited[i]) {
                    topologicalSortUtil(i, visited, stack);
                }
            }

            // Массив для хранения количества путей до каждой вершины
            int[] pathCount = new int[vertices];
            pathCount[source] = 1;

            while (!stack.isEmpty()) {
                int u = stack.pop();

                if (pathCount[u] != 0) {
                    for (Integer v : adjList.get(u)) {
                        pathCount[v] += pathCount[u];
                    }
                }
            }

            return pathCount[target];
        }
    }

    public static void main(String[] args) {
        // Создаем граф. Вершины: A=0, B=1, C=2, D=3, E=4, F=5, G=6
        Graph g = new Graph(7);

        g.addEdge(0, 1); // A -> B
        g.addEdge(0, 2); // A -> C
        g.addEdge(0, 3); // A -> D
        g.addEdge(1, 3); // B -> D
        g.addEdge(1, 4); // B -> E
        g.addEdge(1, 6); // B -> G
        g.addEdge(2, 3); // C -> D
        g.addEdge(2, 6); // C -> G
        g.addEdge(3, 4); // D -> E
        g.addEdge(3, 5); // D -> F
        g.addEdge(3, 6); // D -> G
        g.addEdge(4, 5); // E -> F
        g.addEdge(4, 6); // E -> G
        g.addEdge(5, 6); // F -> G

        int source = 0; // A
        int target = 6; // G

        System.out.println("Количество маршрутов из A в G: " + g.countPaths(source, target));
    }
}