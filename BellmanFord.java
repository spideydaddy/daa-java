import java.util.*;

public class BellmanFord {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int nodes = sc.nextInt();
        int edges = sc.nextInt();

        int[] src = new int[edges];
        int[] dest = new int[edges];
        int[] weight = new int[edges];

        for (int i = 0; i < edges; i++) {

            src[i] = sc.nextInt();
            dest[i] = sc.nextInt();
            weight[i] = sc.nextInt();
        }

        int source = sc.nextInt();

        int[] dist = new int[nodes];

        Arrays.fill(dist, 9999);

        dist[source] = 0;

        for (int i = 0; i < nodes - 1; i++) {

            for (int j = 0; j < edges; j++) {

                int u = src[j];
                int v = dest[j];
                int w = weight[j];

                if (dist[u] != 9999 && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                }
            }
        }

        int negative = 0;

        for (int i = 0; i < edges; i++) {

            int u = src[i];
            int v = dest[i];
            int w = weight[i];

            if (dist[u] != 9999 && dist[u] + w < dist[v]) {
                negative = 1;
                break;
            }
        }

        if (negative == 1) {

            System.out.println("Negative cycle");

        } else {

            for (int i = 0; i < nodes; i++) {
                System.out.println(i + " " + dist[i]);
            }
        }
    }
}