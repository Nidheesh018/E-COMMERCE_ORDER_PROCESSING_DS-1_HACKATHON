import java.io.*;

public class DisplayRecord {

    public void display() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("list.txt"));
            String line;

            System.out.println("ALL RECORDS:");

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");

                System.out.println(
                    "OrderID: " + d[0] +
                    " ProductID: " + d[1] +
                    " CustomerID: " + d[2] +
                    " Qty: " + d[3] +
                    " Price: " + d[4] +
                    " Priority: " + d[5]
                );
            }

            br.close();
        } catch (Exception e) {
            System.out.println("NO DATA FOUND");
        }
    }
}