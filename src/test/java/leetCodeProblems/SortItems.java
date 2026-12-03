package leetCodeProblems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SortItems {

    static class Solution {
        public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
            int totalGroups = m;

            // Assign a separate group to every ungrouped item.
            for (int item = 0; item < n; item++) {
                if (group[item] == -1) {
                    group[item] = totalGroups++;
                }
            }

            List<List<Integer>> groupGraph = buildGraph(totalGroups);
            List<List<Integer>> itemGraph = buildGraph(n);

            int[] groupInDegree = new int[totalGroups];
            int[] itemInDegree = new int[n];

            for (int item = 0; item < n; item++) {
                for (int before : beforeItems.get(item)) {
                    itemGraph.get(before).add(item);
                    itemInDegree[item]++;

                    if (group[before] != group[item]) {
                        groupGraph.get(group[before]).add(group[item]);
                        groupInDegree[group[item]]++;
                    }
                }
            }

            List<Integer> groupOrder = topologicalSort(groupGraph, groupInDegree);

            if (groupOrder.size() != totalGroups) {
                return new int[0];
            }

            List<List<Integer>> itemsByGroup = new ArrayList<>();
            for (int i = 0; i < totalGroups; i++) {
                itemsByGroup.add(new ArrayList<>());
            }

            for (int item = 0; item < n; item++) {
                itemsByGroup.get(group[item]).add(item);
            }

            int[] result = new int[n];
            int resultIndex = 0;

            for (int groupId : groupOrder) {
                List<Integer> groupItems = itemsByGroup.get(groupId);
                Map<Integer, Integer> localPosition = new HashMap<>();

                for (int i = 0; i < groupItems.size(); i++) {
                    localPosition.put(groupItems.get(i), i);
                }

                List<List<Integer>> localGraph = buildGraph(groupItems.size());
                int[] localInDegree = new int[groupItems.size()];

                for (int i = 0; i < groupItems.size(); i++) {
                    int item = groupItems.get(i);

                    for (int before : beforeItems.get(item)) {
                        if (group[before] == groupId) {
                            int from = localPosition.get(before);

                            localGraph.get(from).add(i);
                            localInDegree[i]++;
                        }
                    }
                }

                List<Integer> localOrder = topologicalSort(localGraph, localInDegree);

                if (localOrder.size() != groupItems.size()) {
                    return new int[0];
                }

                for (int localIndex : localOrder) {
                    result[resultIndex++] = groupItems.get(localIndex);
                }
            }

            return result;
        }

        private List<List<Integer>> buildGraph(int size) {
            List<List<Integer>> graph = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                graph.add(new ArrayList<>());
            }

            return graph;
        }

        private List<Integer> topologicalSort(
                List<List<Integer>> graph,
                int[] inDegree
        ) {
            List<Integer> order = new ArrayList<>();
            int[] queue = new int[inDegree.length];
            int head = 0;
            int tail = 0;

            for (int node = 0; node < inDegree.length; node++) {
                if (inDegree[node] == 0) {
                    queue[tail++] = node;
                }
            }

            while (head < tail) {
                int node = queue[head++];
                order.add(node);

                for (int next : graph.get(node)) {
                    if (--inDegree[next] == 0) {
                        queue[tail++] = next;
                    }
                }
            }

            return order;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // Example 1
        int n1 = 8;
        int m1 = 2;
        int[] group1 = {-1, -1, 1, 0, 0, 1, 0, -1};

        List<List<Integer>> beforeItems1 = Arrays.asList(
                List.of(),
                List.of(6),
                List.of(5),
                List.of(6),
                List.of(3, 6),
                List.of(),
                List.of(),
                List.of()
        );

        System.out.println(Arrays.toString(solution.sortItems(n1, m1, group1, beforeItems1)));

        // Example 2
        int n2 = 8;
        int m2 = 2;
        int[] group2 = {-1, -1, 1, 0, 0, 1, 0, -1};

        List<List<Integer>> beforeItems2 = Arrays.asList(
                List.of(),
                List.of(6),
                List.of(5),
                List.of(6),
                List.of(3),
                List.of(),
                List.of(4),
                List.of()
        );

        System.out.println(Arrays.toString(solution.sortItems(n2, m2, group2, beforeItems2)));
    }
}