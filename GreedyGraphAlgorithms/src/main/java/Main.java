import java.util.*;

public class Main {

    public static void main(String[] args) {
        int numVertices = 5;
        List<List<Integer>> adjList = new ArrayList<>();
        for (int i = 0; i < numVertices; i++) {
            adjList.add(new ArrayList<>());
        }

        addEdge(adjList, 0, 1);
        addEdge(adjList, 0, 2);
        addEdge(adjList, 1, 2);
        addEdge(adjList, 1, 3);
        addEdge(adjList, 2, 3);
        addEdge(adjList, 3, 4);

        System.out.println(" Жадная раскраска графа");
        int[] colors = GraphAlgorithms.greedyColoring(numVertices, adjList);
        int maxColor = 0;
        for (int i = 0; i < numVertices; i++) {
            System.out.printf("Вершина %d: цвет %d%n", i, colors[i]);
            maxColor = Math.max(maxColor, colors[i]);
        }
        System.out.println("Использовано цветов: " + (maxColor + 1));

        System.out.println("\n Поиск максимальной клики");
        List<Integer> clique = GraphAlgorithms.greedyMaxClique(numVertices, adjList);
        System.out.println("Максимальная клика: " + clique);
        System.out.println("Размер клики: " + clique.size());
    }

    private static void addEdge(List<List<Integer>> adjList, int u, int v) {
        adjList.get(u).add(v);
        adjList.get(v).add(u);
    }
}