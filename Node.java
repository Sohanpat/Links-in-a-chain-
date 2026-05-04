public class Node {
    private Link data;
    public Node next;

    Node(Link data) {
        this.data = data;
        this.next = null;
    }

    public Link getData() {
        return this.data;
    }
}