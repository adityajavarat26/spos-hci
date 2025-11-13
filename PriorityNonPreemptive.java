import java.util.*;

class Process {
    int pid, at, bt, pr, ct, tat, wt;
}

public class PriorityNonPreemptive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of processes: ");
        int n = sc.nextInt();

        Process p[] = new Process[n];
        for (int i = 0; i < n; i++) {
            p[i] = new Process();
            p[i].pid = i + 1;
            System.out.print("Enter Arrival Time of P" + (i + 1) + ": ");
            p[i].at = sc.nextInt();
            System.out.print("Enter Burst Time of P" + (i + 1) + ": ");
            p[i].bt = sc.nextInt();
            System.out.print("Enter Priority of P" + (i + 1) + ": ");
            p[i].pr = sc.nextInt();
            System.out.println();
        }
        int time = 0, completed = 0;
        boolean visited[] = new boolean[n];

        while (completed != n) {
            int index = -1;
            int bestPriority = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (p[i].at <= time && !visited[i]) {
                    if (p[i].pr < bestPriority) {
                        bestPriority = p[i].pr;
                        index = i;
                    }
                }
            }

            if (index == -1) {
                time++;
            } else {
                visited[index] = true;
                time += p[index].bt;
                p[index].ct = time;
                completed++;
            }
        }

        double totalTAT = 0, totalWT = 0;

        System.out.println("\nProcess\tAT\tBT\tPR\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            p[i].tat = p[i].ct - p[i].at;
            p[i].wt = p[i].tat - p[i].bt;
            totalTAT += p[i].tat;
            totalWT += p[i].wt;
            System.out.println("P" + p[i].pid + "\t" + p[i].at + "\t" + p[i].bt + "\t" + p[i].pr + "\t" + p[i].ct + "\t" + p[i].tat + "\t" + p[i].wt);
        }

        double avgTAT = totalTAT / n;
        double avgWT = totalWT / n;

        System.out.printf("\nTotal Turnaround Time: %.2f", totalTAT);
        System.out.printf("\nTotal Waiting Time: %.2f", totalWT);
        System.out.printf("\nAverage Turnaround Time: %.2f", avgTAT);
        System.out.printf("\nAverage Waiting Time: %.2f\n", avgWT);

        sc.close();
    }
}
