import java.io.*;

public class SortRecord {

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
        } catch (Exception e) {}
    }

    void bubble() {
        load();

        for (int i = 0; i < n - 1; i++)
            for (int j = 0; j < n - i - 1; j++)
                if (arr[j][5] > arr[j + 1][5]) {
                    int[] t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                }

        display();
    }

    void display() {
        for (int i = 0; i < n; i++)
            System.out.println(arr[i][0] + " Priority: " + arr[i][5]);
    }
}