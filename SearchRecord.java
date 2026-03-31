import java.io.*;
import java.util.*;

public class SearchRecord {

    int[][] arr;
    int n = 0;

    void load() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("list.txt"));
            int count = 0;
            while (br.readLine() != null) count++;
            br.close();

            arr = new int[count][6];

            br = new BufferedReader(new FileReader("list.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                for (int i = 0; i < 6; i++)
                    arr[n][i] = Integer.parseInt(d[i]);
                n++;
            }
            br.close();
        } catch (Exception e) {
            System.out.println("FILE ERROR");
        }
    }

    void linearSearch() {
        load();
        Scanner sc = new Scanner(System.in);

        System.out.println("ENTER CUSTOMER ID:");
        int key = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (arr[i][2] == key) {
                System.out.println(Arrays.toString(arr[i]));
                return;
            }
        }
        System.out.println("NOT FOUND");
    }

    void binarySearch() {
        load();
        sort();

        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER ORDER ID:");
        int key = sc.nextInt();

        int l = 0, h = n - 1;

        while (l <= h) {
            int m = (l + h) / 2;

            if (arr[m][0] == key) {
                System.out.println(Arrays.toString(arr[m]));
                return;
            } else if (arr[m][0] < key) l = m + 1;
            else h = m - 1;
        }
        System.out.println("NOT FOUND");
    }

    void sort() {
        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j][0] > arr[j + 1][0]) {
                    int[] t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }
    }
}