public class HashTable {

    int table[] = new int[10];

    HashTable() {
        for (int i = 0; i < 10; i++)
            table[i] = -1;
    }

    void insert(int key) {
        int index = key % 10;

        while (table[index] != -1)
            index = (index + 1) % 10;

        table[index] = key;
    }

    void display() {
        for (int i = 0; i < 10; i++)
            System.out.println(i + " -> " + table[i]);
    }
}