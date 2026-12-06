package leetCodeProblems;

import java.util.*;

public class ValidArrangement {

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int start = pair[0];
            int end = pair[1];

            graph.computeIfAbsent(start, k -> new ArrayDeque<>()).add(end);
            outDegree.merge(start, 1, Integer::sum);
            inDegree.merge(end, 1, Integer::sum);
        }

        int startNode = pairs[0][0];

        for (int node : graph.keySet()) {
            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);

            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int node = stack.peek();
            Deque<Integer> neighbors = graph.get(node);

            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.poll());
            } else {
                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int[][] result = new int[pairs.length][2];

        for (int i = 0; i + 1 < path.size(); i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of pairs: ");
        int n = scanner.nextInt();

        int[][] pairs = new int[n][2];

        System.out.println("Enter each pair as: start end");
        for (int i = 0; i < n; i++) {
            pairs[i][0] = scanner.nextInt();
            pairs[i][1] = scanner.nextInt();
        }

        int[][] arrangement = new ValidArrangement().validArrangement(pairs);

        System.out.println("Valid arrangement:");
        System.out.println(Arrays.deepToString(arrangement));

        scanner.close();
    }
}