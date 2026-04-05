package task_1003;

import java.util.*;
import java.io.*;

public class Main {

    static int[] parent;
    static int[] rnk;
    static int[] par;

    static int find(int x) {
        if (parent[x] == x) return x;
        int p = parent[x];
        int root = find(p);
        par[x] ^= par[p];
        parent[x] = root;
        return root;
    }

    static boolean union(int x, int y, int rel) {
        int rx = find(x), ry = find(y);
        int px = par[x], py = par[y];
        if (rx == ry) {
            return (px ^ py) == rel;
        }
        if (rnk[rx] < rnk[ry]) {
            parent[rx] = ry;
            par[rx] = px ^ py ^ rel;
        } else if (rnk[rx] > rnk[ry]) {
            parent[ry] = rx;
            par[ry] = px ^ py ^ rel;
        } else {
            parent[ry] = rx;
            par[ry] = px ^ py ^ rel;
            rnk[rx]++;
        }
        return true;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) continue;
            int n = Integer.parseInt(line);
            if (n == -1) break;

            int q = Integer.parseInt(br.readLine().trim());

            int[] ql = new int[q];
            int[] qr = new int[q];
            int[] qrel = new int[q];

            Set<Integer> coordSet = new TreeSet<>();
            coordSet.add(0);
            for (int i = 0; i < q; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine());
                ql[i] = Integer.parseInt(st.nextToken());
                qr[i] = Integer.parseInt(st.nextToken());
                qrel[i] = st.nextToken().equals("odd") ? 1 : 0;
                coordSet.add(ql[i] - 1);
                coordSet.add(qr[i]);
            }

            List<Integer> coords = new ArrayList<>(coordSet);
            Map<Integer, Integer> idx = new HashMap<>();
            for (int i = 0; i < coords.size(); i++) idx.put(coords.get(i), i);

            int sz = coords.size();
            parent = new int[sz];
            rnk = new int[sz];
            par = new int[sz];
            for (int i = 0; i < sz; i++) parent[i] = i;

            int answer = q;
            for (int i = 0; i < q; i++) {
                int li = idx.get(ql[i] - 1);
                int ri = idx.get(qr[i]);
                if (!union(li, ri, qrel[i])) {
                    answer = i;
                    break;
                }
            }

            System.out.println(answer);
        }
    }
}
