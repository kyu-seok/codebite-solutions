/**
 * Definition for a graph node.
 * class Node {
 *     public int val;
 *     public List<Node> neighbors;
 *     public Node() { val = 0; neighbors = new ArrayList<>(); }
 *     public Node(int val) { this.val = val; neighbors = new ArrayList<>(); }
 *     public Node(int val, List<Node> neighbors) { this.val = val; this.neighbors = neighbors; }
 * }
 */
class Solution {
    public Node cloneMap(Node node) {
        if (node == null) return null;

        Map<Node, Node> map = new HashMap<>();
        Queue<Node> queue = new ArrayDeque<>();

        map.put(node, new Node(node.val));
        queue.offer(node);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            Node currClone = map.get(curr);

            for (Node child : curr.neighbors) {
                if (!map.containsKey(child)) {
                    map.put(child, new Node(child.val));
                    queue.offer(child);
                }
                currClone.neighbors.add(map.get(child));
            }
        }

        return map.get(node);
    }
}