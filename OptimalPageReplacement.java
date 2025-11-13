import java.util.*;

public class OptimalPageReplacement {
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
        Arrays.fill(frames, -1); // -1 indicates empty frame

        int pageFaults = 0;

        System.out.println("\nPage\tFrames");

        for (int i = 0; i < n; i++) {
            boolean hit = false;

            // Check if page is already in frames
            for (int j = 0; j < framesCount; j++) {
                if (frames[j] == pages[i]) {
                    hit = true;
                    break;
                }
            }

            if (!hit) {
                pageFaults++;

                int replaceIndex = -1;
                int farthest = i;

                boolean emptyFound = false;
                for (int j = 0; j < framesCount; j++) {
                    if (frames[j] == -1) {
                        replaceIndex = j;
                        emptyFound = true;
                        break;
                    }
                }

                // If no empty frame, find page that will not be used for longest future time
                if (!emptyFound) {
                    int farthestUse = -1;
                    for (int j = 0; j < framesCount; j++) {
                        int nextUse = Integer.MAX_VALUE;
                        for (int k = i + 1; k < n; k++) {
                            if (frames[j] == pages[k]) {
                                nextUse = k;
                                break;
                            }
                        }
                        if (nextUse > farthestUse) {
                            farthestUse = nextUse;
                            replaceIndex = j;
                        }
                    }
                }

                frames[replaceIndex] = pages[i]; // Replace page
            }

            // Display current frames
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

