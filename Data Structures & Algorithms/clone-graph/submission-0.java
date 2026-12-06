/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node == null){
            return null;
        }
        HashMap<Node, Node> visited = new HashMap<>(); 
        Queue<Node> queue = new LinkedList<>();
        Node newGraph = new Node(node.val);
        visited.put(node, newGraph);
        queue.add(node);

        

        while(!queue.isEmpty()){
            Node curr = queue.poll();
            for(Node neighbor: curr.neighbors){

            if (!visited.containsKey(neighbor)){
                Node newNode = new Node();
                newNode.val = neighbor.val;
                visited.put(neighbor, newNode);
                queue.add(neighbor);
            }
            Node neighborCopy = visited.get(neighbor);
            visited.get(curr).neighbors.add(neighborCopy);
           

            }
            
        }
        return newGraph;
    }
}