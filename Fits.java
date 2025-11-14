import java.util.*;

public class Fits {

    public static void firstFit(int blockSize[], int m, int processSize[], int n) {
        int[] blocks = Arrays.copyOf(blockSize, m);
        int[] allocation = new int[n];
        Arrays.fill(allocation, -1);

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (blocks[j] >= processSize[i]) {
                    allocation[i] = j;
                    blocks[j] -= processSize[i];
                    break;
                }
            }
        }

        printResult(processSize, allocation, "FIRST FIT");
    }

    public static void nextFit(int blockSize[], int m, int processSize[], int n) {
        int[] blocks = Arrays.copyOf(blockSize, m);
        int[] allocation = new int[n];
        Arrays.fill(allocation, -1);

        int lastAllocated = 0;

        for (int i = 0; i < n; i++) {
            int count = 0;
            int j = lastAllocated;

            while (count < m) {
                if (blocks[j] >= processSize[i]) {
                    allocation[i] = j;
                    blocks[j] -= processSize[i];
                    lastAllocated = j;
                    break;
                }
                j = (j + 1) % m;
                count++;
            }
        }

        printResult(processSize, allocation, "NEXT FIT");
    }

    public static void bestFit(int blockSize[], int m, int processSize[], int n) {
        int[] blocks = Arrays.copyOf(blockSize, m);
        int[] allocation = new int[n];
        Arrays.fill(allocation, -1);

        for (int i = 0; i < n; i++) {
            int bestIdx = -1;
            for (int j = 0; j < m; j++) {
                if (blocks[j] >= processSize[i]) {
                    if (bestIdx == -1 || blocks[j] < blocks[bestIdx]) {
                        bestIdx = j;
                    }
                }
            }
            if (bestIdx != -1) {
                allocation[i] = bestIdx;
                blocks[bestIdx] -= processSize[i];
            }
        }

        printResult(processSize, allocation, "BEST FIT");
    }

    public static void worstFit(int blockSize[], int m, int processSize[], int n) {
        int[] blocks = Arrays.copyOf(blockSize, m);
        int[] allocation = new int[n];
        Arrays.fill(allocation, -1);

        for (int i = 0; i < n; i++) {
            int worstIdx = -1;
            for (int j = 0; j < m; j++) {
                if (blocks[j] >= processSize[i]) {
                    if (worstIdx == -1 || blocks[j] > blocks[worstIdx]) {
                        worstIdx = j;
                    }
                }
            }
            if (worstIdx != -1) {
                allocation[i] = worstIdx;
                blocks[worstIdx] -= processSize[i];
            }
        }

        printResult(processSize, allocation, "WORST FIT");
    }

    public static void printResult(int[] processSize, int[] allocation, String title) {
        System.out.println("\n----------- " + title + " RESULT -----------");
        System.out.println("Process\tSize\tBlock");
        for (int i = 0; i < processSize.length; i++) {
            System.out.print("P" + (i + 1) + "\t" + processSize[i] + "\t");
            if (allocation[i] != -1)
                System.out.println((allocation[i] + 1));
            else
                System.out.println("Not Allocated");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of memory blocks: ");
        int m = sc.nextInt();
        int[] blockSize = new int[m];

        for (int i = 0; i < m; i++) {
            System.out.print("Enter size of block " + (i + 1) + ": ");
            blockSize[i] = sc.nextInt();
        }

        System.out.print("\nEnter number of processes: ");
        int n = sc.nextInt();
        int[] processSize = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter size of process " + (i + 1) + ": ");
            processSize[i] = sc.nextInt();
        }

        int choice;
        do {
            System.out.println("\n====== MEMORY ALLOCATION MENU ======");
            System.out.println("1. First Fit");
            System.out.println("2. Next Fit");
            System.out.println("3. Best Fit");
            System.out.println("4. Worst Fit");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: firstFit(blockSize, m, processSize, n); break;
                case 2: nextFit(blockSize, m, processSize, n); break;
                case 3: bestFit(blockSize, m, processSize, n); break;
                case 4: worstFit(blockSize, m, processSize, n); break;
                case 5: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}

