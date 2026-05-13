import java.util.*;

public class Dijkstra {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int e = sc.nextInt();

        ArrayList<int[]>[] graph = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < e; i++) {

            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();

            graph[u].add(new int[]{v, w});
            graph[v].add(new int[]{u, w});
        }

        int source = sc.nextInt();

        int[] dist = new int[n];

        Arrays.fill(dist, 9999);

        dist[source] = 0;

        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> a[1] - b[1]);

        pq.add(new int[]{source, 0});

        while (!pq.isEmpty()) {

            int[] temp = pq.poll();

            int node = temp[0];
            int d = temp[1];

            for (int[] edge : graph[node]) {

                int next = edge[0];
                int weight = edge[1];

                if (d + weight < dist[next]) {

                    dist[next] = d + weight;

                    pq.add(new int[]{next, dist[next]});
                }
            }
        }

        for (int i = 0; i < n; i++) {

            System.out.println(i + " " + dist[i]);
        }
    }
}