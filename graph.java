import java.util.Arrays;

public class graph {

    static int solutions = 0;

    static boolean isSafe(int[][] graph, int[] color,
                          int vertex, int c) {

        for (int i = 0; i < graph.length; i++) {

            if (graph[vertex][i] == 1 && color[i] == c) {
                return false;
            }
        }

        return true;
    }

    static void solve(int[][] graph, int[] color,
                      int vertex, int m) {

        // Base condition
        if (vertex == graph.length) {

            solutions++;

            System.out.println("Solution " + solutions
                    + ": " + Arrays.toString(color));

            return;
        }

        // Try every possible color
        for (int c = 1; c <= m; c++) {

            if (isSafe(graph, color, vertex, c)) {

                // Assign color
                color[vertex] = c;

                // Color next vertex
                solve(graph, color, vertex + 1, m);

                // Backtracking
                color[vertex] = 0;
            }
        }
    }

    public static void main(String[] args) {

        int[][] graph = {
            {0, 1, 1, 1},
            {1, 0, 1, 0},
            {1, 1, 0, 1},
            {1, 0, 1, 0}
        };

        int m = 3;

        int[] color = new int[4];

        long startTime = System.nanoTime();

        solve(graph, color, 0, m);

        long endTime = System.nanoTime();

        System.out.println("Total Solutions: " + solutions);

        System.out.println("Execution Time: "
                + (endTime - startTime) + " ns");
    }
}