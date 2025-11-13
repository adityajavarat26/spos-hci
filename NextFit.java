import java.util.Scanner;
import java.util.Arrays;
public class NextFit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of memory blocks: ");
        int m = sc.nextInt();
        int[] blockSize = new int[m];
        for (int i = 0; i < m; i++) {
            System.out.print("Enter size of block " + (i + 1) + ": ");
            blockSize[i] = sc.nextInt();
        }
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();
        int[] processSize = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter size of process " + (i + 1) + ": ");
            processSize[i] = sc.nextInt();
        }
        int[] allocation = new int[n];
        Arrays.fill(allocation, -1);
        int lastAllocatedIndex = 0;
        for (int i = 0; i < n; i++) {
            int count = 0;
            int j = lastAllocatedIndex;
            boolean allocated = false;
            while (count < m) {
                if (blockSize[j] >= processSize[i]) {
                    allocation[i] = j;
                    blockSize[j] -= processSize[i];
                    lastAllocatedIndex = j; 
                    allocated = true;
                    break;
                }
                j = (j + 1) % m;
                count++;
            }
            if (!allocated) {
                allocation[i] = -1; 
            }
        }
        System.out.println("\nProcess No.\tProcess Size\tBlock No.");
        for (int i = 0; i < n; i++) {
            System.out.print((i + 1) + "\t\t" + processSize[i] + "\t\t");
            if (allocation[i] != -1) {
                System.out.println(allocation[i] + 1);
            } else {
                System.out.println("Not Allocated");
            }
        }
        sc.close();
    }
}

