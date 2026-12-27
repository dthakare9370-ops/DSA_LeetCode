class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        // Map to store <Original Node, Copied Node>
        Map<Node, Node> map = new HashMap<>();

        // Pass 1: Create a copy of every node and store it in the map
        Node curr = head;
        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        // Pass 2: Connect the next and random pointers for the copied nodes
        curr = head;
        while (curr != null) {
            Node copyNode = map.get(curr);
            copyNode.next = map.get(curr.next);
            copyNode.random = map.get(curr.random);
            curr = curr.next;
        }

        return map.get(head);
    }
}
