import java.util.Iterator;
import java.util.Stack;
import java.util.NoSuchElementException;

public class BST<K extends Comparable<K>, V> implements Iterable<BST<K, V>.Entry> {
    private Node root;
    private int size = 0;

    private class Node {
        private K key;
        private V val;
        private Node left, right;

        public Node(K key, V val) {
            this.key = key;
            this.val = val;
        }
    }

    public class Entry {
        private final K key;
        private final V val;

        public Entry(K key, V val) {
            this.key = key;
            this.val = val;
        }

        public K getKey() { return key; }
        public V getValue() { return val; }
    }

    public int size() {
        return size;
    }

    public void put(K key, V val) {
        if (root == null) {
            root = new Node(key, val);
            size++;
            return;
        }

        Node curr = root;
        Node parent = null;
        while (curr != null) {
            parent = curr;
            int cmp = key.compareTo(curr.key);
            if (cmp < 0) curr = curr.left;
            else if (cmp > 0) curr = curr.right;
            else {
                curr.val = val;
                return;
            }
        }

        int cmp = key.compareTo(parent.key);
        if (cmp < 0) parent.left = new Node(key, val);
        else parent.right = new Node(key, val);
        size++;
    }

    public V get(K key) {
        Node curr = root;
        while (curr != null) {
            int cmp = key.compareTo(curr.key);
            if (cmp < 0) curr = curr.left;
            else if (cmp > 0) curr = curr.right;
            else return curr.val;
        }
        return null;
    }

    public void delete(K key) {
        Node curr = root, parent = null;
        while (curr != null && !curr.key.equals(key)) {
            parent = curr;
            if (key.compareTo(curr.key) < 0) curr = curr.left;
            else curr = curr.right;
        }

        if (curr == null) return;

        if (curr.left == null || curr.right == null) {
            Node newCurr = (curr.left == null) ? curr.right : curr.left;
            if (parent == null) root = newCurr;
            else if (parent.left == curr) parent.left = newCurr;
            else parent.right = newCurr;
            size--;
        }
        // Случай 3: 2 потомка
        else {
            Node successorParent = curr;
            Node successor = curr.right;
            while (successor.left != null) {
                successorParent = successor;
                successor = successor.left;
            }

            curr.key = successor.key;
            curr.val = successor.val;

            if (successorParent.left == successor) successorParent.left = successor.right;
            else successorParent.right = successor.right;
            size--;
        }
    }

    @Override
    public Iterator<Entry> iterator() {
        return new InOrderIterator();
    }

    private class InOrderIterator implements Iterator<Entry> {
        private final Stack<Node> stack = new Stack<>();

        public InOrderIterator() {
            pushLeft(root);
        }

        private void pushLeft(Node node) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
        }

        @Override
        public boolean hasNext() {
            return !stack.isEmpty();
        }

        @Override
        public Entry next() {
            if (!hasNext()) throw new NoSuchElementException();
            Node node = stack.pop();
            Entry entry = new Entry(node.key, node.val);
            if (node.right != null) {
                pushLeft(node.right);
            }
            return entry;
        }
    }
}