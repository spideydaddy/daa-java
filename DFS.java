import java.util.*;

public class DFS {

    static ArrayList<Integer>[] graph;
    static boolean[] visited;

    static void dfs(int node) {

        visited[node] = true;

        System.out.print(node + " ");

        for (int next : graph[node]) {

            if (!visited[next]) {

                dfs(next);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();

        graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < e; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();

            graph[u].add(v);
            graph[v].add(u);
        }

        int start = sc.nextInt();

        visited = new boolean[n];

        dfs(start);
    }
}