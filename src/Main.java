import java.util.Random;

public class Main {
    public static void main(String[] args) {
        MyHashTable<MyTestingClass, String> table = new MyHashTable<>();
        Random rand = new Random();

        for (int i = 0; i < 10000; i++) {
            MyTestingClass key = new MyTestingClass(rand.nextInt(100000), "Student" + i);
            table.put(key, "Value" + i);
        }

        table.printBucketSizes();

        BST<Integer, String> tree = new BST<>();

        tree.put(5, "Пять");
        tree.put(3, "Три");
        tree.put(7, "Семь");
        tree.put(2, "Два");
        tree.put(4, "Четыре");

        tree.size();

        for (var elem : tree) {
            System.out.println("key is " + elem.getKey() + ", value is " + elem.getValue());
        }

        tree.get(4);

        tree.delete(3);
    }


}