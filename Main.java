import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FenwickTree ft = null;

        while (true) {
            System.out.println("\n--- Fenwick Tree Menu ---");
            System.out.println("1. Build from input");
            System.out.println("2. Build from file");
            System.out.println("3. Update element");
            System.out.println("4. Range Sum Query");
            System.out.println("5. Prefix Sum Query");
            System.out.println("6. Set element");
            System.out.println("7. Scale tree");
            System.out.println("8. Find Lower Bound (Index for Prefix Sum)");
            System.out.println("9. Visualize");
            System.out.println("0. Exit");
            System.out.print("Select option: ");

            String choice = scanner.next();

            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter size: ");
                        int n = scanner.nextInt();
                        int[] arr = new int[n];
                        System.out.println("Enter elements:");
                        for (int i = 0; i < n; i++) {
                            arr[i] = scanner.nextInt();
                        }
                        ft = new FenwickTree(n);
                        ft.build(arr);
                        System.out.println("Tree built.");
                        break;
                    case "2":
                        System.out.print("Enter filename: ");
                        String filename = scanner.next();
                        ft = buildFromFile(filename);
                        System.out.println("Tree built from file.");
                        break;
                    case "3":
                        if (ft == null) throw new IllegalStateException("Tree not built yet.");
                        System.out.print("Enter index and delta: ");
                        int idx = scanner.nextInt();
                        int delta = scanner.nextInt();
                        ft.update(idx, delta);
                        System.out.println("Updated.");
                        break;
                    case "4":
                        if (ft == null) throw new IllegalStateException("Tree not built yet.");
                        System.out.print("Enter left and right indices: ");
                        int l = scanner.nextInt();
                        int r = scanner.nextInt();
                        System.out.println("Range Sum: " + ft.rangeSum(l, r));
                        break;
                    case "5":
                        if (ft == null) throw new IllegalStateException("Tree not built yet.");
                        System.out.print("Enter index: ");
                        int pIdx = scanner.nextInt();
                        System.out.println("Prefix Sum: " + ft.prefixSum(pIdx));
                        break;
                    case "6":
                        if (ft == null) throw new IllegalStateException("Tree not built yet.");
                        System.out.print("Enter index and value: ");
                        int sIdx = scanner.nextInt();
                        int val = scanner.nextInt();
                        ft.set(sIdx, val);
                        System.out.println("Set.");
                        break;
                    case "7":
                        if (ft == null) throw new IllegalStateException("Tree not built yet.");
                        System.out.print("Enter scale factor: ");
                        int factor = scanner.nextInt();
                        ft.scale(factor);
                        System.out.println("Scaled.");
                        break;
                    case "8":
                        if (ft == null) throw new IllegalStateException("Tree not built yet.");
                        System.out.print("Enter target prefix sum: ");
                        int target = scanner.nextInt();
                        System.out.println("Lower Bound Index: " + ft.findLowerBound(target));
                        break;
                    case "9":
                        if (ft == null) throw new IllegalStateException("Tree not built yet.");
                        ft.visualize();
                        break;
                    case "0":
                        System.out.println("Exiting.");
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                scanner.nextLine(); 
            }
        }
    }

    private static FenwickTree buildFromFile(String filename) throws FileNotFoundException {
        File file = new File(filename);
        Scanner fileScanner = new Scanner(file);
        
        int count = 0;
        while (fileScanner.hasNextInt()) {
            count++;
            fileScanner.nextInt();
        }
        fileScanner.close();

        fileScanner = new Scanner(file);
        int[] arr = new int[count];
        for (int i = 0; i < count; i++) {
            arr[i] = fileScanner.nextInt();
        }
        fileScanner.close();

        FenwickTree ft = new FenwickTree(count);
        ft.build(arr);
        return ft;
    }
}
