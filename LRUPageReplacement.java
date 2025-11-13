import java.util.*;

public class LRUPageReplacement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of pages: ");
        int n = sc.nextInt();
        int[] pages = new int[n];
        System.out.println("Enter page reference sequence:");
        for (int i = 0; i < n; i++) {
            pages[i] = sc.nextInt();
        }

        System.out.print("Enter number of frames: ");
        int framesCount = sc.nextInt();

        int[] frames = new int[framesCount];
        Arrays.fill(frames, -1);

        int pageFaults = 0;
        Map<Integer, Integer> recentUse = new HashMap<>(); 

        System.out.println("\nPage\tFrames");
        for (int i = 0; i < n; i++) {
            boolean hit = false;
            for (int j = 0; j < framesCount; j++) {
                if (frames[j] == pages[i]) {
                    hit = true;
                    break;
                }
            }

            if (!hit) {
                pageFaults++;

                // Find the least recently used page
                int lruIndex = -1;
                int minRecent = Integer.MAX_VALUE;
                boolean emptyFound = false;

                for (int j = 0; j < framesCount; j++) {
                    if (frames[j] == -1) {
                        lruIndex = j;
                        emptyFound = true;
                        break;
                    } else if (recentUse.get(frames[j]) < minRecent) {
                        minRecent = recentUse.get(frames[j]);
                        lruIndex = j;
                    }
                }

                frames[lruIndex] = pages[i]; 
            }

            recentUse.put(pages[i], i);

            System.out.print(pages[i] + "\t");
            for (int f : frames) {
                if (f != -1)
                    System.out.print(f + " ");
                else
                    System.out.print("- ");
            }
            System.out.println();
        }

        System.out.println("\nTotal Page Faults: " + pageFaults);
        sc.close();
    }
}

