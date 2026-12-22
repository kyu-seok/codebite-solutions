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
        Set<Node> visited = new HashSet<>();

        Queue<Node> queue = new LinkedList<>();

        queue.offer(node);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();

            if (visited.contains(curr)) continue;
            visited.add(curr);

            if (!map.containsKey(curr)) {
                Node currClone = new Node(curr.val);
                map.put(curr, currClone);
            }

            Node currClone = map.get(curr);

            for (Node child : curr.neighbors) {
                // if (!visited.contains(child))
                queue.offer(child);
                if (!map.containsKey(child)) {
                    map.put(child, new Node(child.val));
                }
                Node childClone = map.get(child);

                currClone.neighbors.add(childClone);
            }
        }

        return map.get(node);
    }
}
