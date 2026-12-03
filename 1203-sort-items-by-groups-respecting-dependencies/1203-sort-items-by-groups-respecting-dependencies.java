class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
           int id = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = id++;
            }
        }

             List<Integer>[] itemGraph = new ArrayList[n];
        int[] itemIn = new int[n];
        for (int i = 0; i < n; i++) {
               itemGraph[i] = new ArrayList<>();
        }

        List<Integer>[] groupGraph = new ArrayList[id];
        int[] groupIn = new int[id];
        for (int i = 0; i < id; i++) {
           
            groupGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                itemGraph[prev].add(i);
                itemIn[i]++;

                if (group[prev] != group[i]) {
                    groupGraph[group[prev]].add(group[i]);
                    groupIn[group[i]]++;
                }
            }
        }

        List<Integer> items = getOrder(itemGraph, itemIn);
        if (items.size() < n) return new int[0];

        List<Integer> groups = getOrder(groupGraph, groupIn);
        if (groups.size() < id) return new int[0];

        List<Integer>[] map = new ArrayList[id];
        for (int i = 0; i < id; i++) {
            map[i] = new ArrayList<>();
        }

        for (int x : items) {
            map[group[x]].add(x);
        }

        int[] res = new int[n];
        int k = 0;
        for (int g : groups) {
            for (int x : map[g]) {
                res[k++] = x;
            }
        }

        return res;
    }

    private List<Integer> getOrder(List<Integer>[] graph, int[] in) {
        List<Integer> order = new ArrayList<>();
        ArrayDeque<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < in.length; i++) {
            if (in[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);

            for (int v : graph[u]) {
                in[v]--;
                if (in[v] == 0) {
                    q.offer(v);
                }
            }
        }

        return order;
    }
}