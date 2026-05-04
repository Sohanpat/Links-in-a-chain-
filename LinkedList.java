public class LinkedList {
    private Node head;

    LinkedList() {
        this.head = null;
    }

    // Attach a new Link to the end of the list
    public void append(Link link) {
        Node newNode = new Node(link);

        // If list is empty, new node becomes the head
        if (head == null) {
            head = newNode;
            return;
        }

        // Otherwise, traverse to the last node and attach
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Traverse the list from HEAD to end, printing each Link's material
    public void traverse() {
        Node current = head;

        if (current == null) {
            System.out.println("List is empty.");
            return;
        }

        System.out.print("HEAD -> ");
        while (current != null) {
            System.out.print("[" + current.getData().getMaterial() + "]");
            if (current.next != null) System.out.print(" -> ");
            current = current.next;
        }
        System.out.println(" -> NULL");
    }
}