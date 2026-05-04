public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        // Create Link objects
        Link gold   = new Link("Gold");
        Link silver = new Link("Silver");
        Link bronze = new Link("Bronze");

        // Attach each link to the list
        list.append(gold);
        list.append(silver);
        list.append(bronze);

        // Traverse from HEAD to end
        list.traverse();
        // HEAD -> [Gold] -> [Silver] -> [Bronze] -> NULL
    }
}