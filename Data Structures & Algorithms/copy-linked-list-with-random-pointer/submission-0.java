/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;

    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head == null) return head;

        Node head2 = new Node(head.val);
        Node ptr = head2;
        Node temp = head.next;
        HashMap<Node, Node> map = new HashMap<>();
        map.put(head ,head2);

        while(temp != null){
            Node temp2 = new Node(temp.val);
            ptr.next = temp2;
            map.put(temp, temp2);
            temp = temp.next;
            ptr = ptr.next;
        }

        temp = head;
        ptr = head2;
        while(temp != null){
            Node random = map.get(temp.random); 
            ptr.random = random;
            temp = temp.next;
            ptr = ptr.next;
        }
        return head2;
    }
}