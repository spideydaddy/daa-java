import java.util.*;

public class BFSTraversal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();

        ArrayList<Integer>[] graph = new ArrayList[n];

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

        boolean[] visited = new boolean[n];

        Queue<Integer> q = new LinkedList<>();

        q.add(start);

        visited[start] = true;

        while (!q.isEmpty()) {

            int node = q.poll();

            System.out.print(node + " ");

            for (int next : graph[node]) {

                if (!visited[next]) {

                    visited[next] = true;

                    q.add(next);
                }
            }
        }
    }
}