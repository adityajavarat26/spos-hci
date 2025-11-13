import java.util.*;

public class SJF_Preemptive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        int pid[] = new int[n];
        int at[] = new int[n];
        int bt[] = new int[n];
        int rt[] = new int[n];
        int ct[] = new int[n];

       
        for (int i = 0; i < n; i++) {
            System.out.print("Arrival Time of P" + (i + 1) + ": ");
            at[i] = sc.nextInt();
            System.out.print("Burst Time of P" + (i + 1) + ": ");
            bt[i] = sc.nextInt();
            pid[i] = i + 1;
            rt[i] = bt[i];
        }

        int completed = 0, time = 0, shortest = 0;
        boolean found;

        // Scheduling logic
        while (completed < n) {
            int min = Integer.MAX_VALUE;
            found = false;

            for (int i = 0; i < n; i++) {
                if (at[i] <= time && rt[i] < min && rt[i] > 0) {
                    min = rt[i];
                    shortest = i;
                    found = true;
                }
            }

            if (!found) {
                time++;
                continue;
            }

            rt[shortest]--;

            if (rt[shortest] == 0) {
                completed++;
                ct[shortest] = time + 1;
            }

            time++;
        }

        int tat[] = new int[n];
        int wt[] = new int[n];
        double totalTAT = 0, totalWT = 0;

        // Calculate TAT and WT
        for (int i = 0; i < n; i++) {
            tat[i] = ct[i] - at[i];
            wt[i] = tat[i] - bt[i];
            totalTAT += tat[i];
            totalWT += wt[i];
        }

        double avgTAT = totalTAT / n;
        double avgWT = totalWT / n;

        // Display results
        System.out.println("\nP\tAT\tBT\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            System.out.println("P" + pid[i] + "\t" + at[i] + "\t" + bt[i] + "\t" + ct[i] + "\t" + tat[i] + "\t" + wt[i]);
        }

        System.out.printf("\nAverage Turnaround Time: %.2f", avgTAT);
        System.out.printf("\nAverage Waiting Time: %.2f\n", avgWT);

        sc.close();
    }
}
