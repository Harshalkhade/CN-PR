// Write a program to simulate Go back N of Sliding Window Protocol in peer to peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode.

import java.util.Scanner;
public class GoBackN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of frames: ");
        int n = sc.nextInt();
        System.out.print("Enter window size: ");
        int windowSize = sc.nextInt();
        System.out.print("Enter frame number to simulate loss: ");
        int lostFrame = sc.nextInt();
        if (n < 1 || windowSize < 1 || lostFrame < -1 || lostFrame >= n) {
            System.out.println("Use positive counts and a loss index from 0 to frames - 1, or -1.");
            sc.close();
            return;
        }
        int base = 0;
        System.out.println("\n--- Go-Back-N Simulation ---");
        while (base < n) {
            int end = base + Math.min(windowSize, n - base);
            System.out.println("\nSending window:");
            for (int i = base; i < end; i++) {
                System.out.println("Sending Frame " + i);
                if (i == lostFrame) {
                    System.out.println("Frame " + i + " LOST!");
                }
                else if (i > lostFrame && lostFrame >= base) {
                    System.out.println("Frame " + i +
                            " received but discarded (waiting for Frame "
                            + lostFrame + ")");
                }
                else {
                    System.out.println("ACK " + i + " received");
                }
            }
            if (lostFrame >= base && lostFrame < end) {
                System.out.println("\nTimeout for Frame " +
                        lostFrame);
                System.out.println(
                        "Go-Back-N: Retransmitting from Frame "
                        + lostFrame);
                for (int i = lostFrame; i < end; i++) {
                    System.out.println("Retransmitting Frame " + i);
                    System.out.println("ACK " + i + " received");
                }
                base = end;
                lostFrame = -1;
            } else {
                base = end;
            }
        }
        System.out.println("\nAll frames transmitted successfully.");
        sc.close();
    }
}
