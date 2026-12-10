// Write a program using TCP Berkeley socket primitives for wired /wireless network for following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode.
// Calculator (Arithmetic)
// Calculator (Trigonometry)

import java.io.*;
import java.net.*;
import java.util.Scanner;
public class TCPClient {
    private static final String SERVER_IP = "127.0.0.1";
    private static final int PORT = 5000;
    public static void main(String[] args) {
        System.out.println("===== TCP CLIENT =====");
        try (
                Socket socket = new Socket(args.length == 0 ? SERVER_IP : args[0], PORT);
                DataInputStream in =
                new DataInputStream(socket.getInputStream());
                DataOutputStream out =
                new DataOutputStream(socket.getOutputStream());
                Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("Connected to server.");
            boolean running = true;
            while (running) {
                System.out.println();
                System.out.println("===== TCP PRACTICAL MENU =====");
                System.out.println("3. Arithmetic Calculator");
                System.out.println("4. Trigonometry Calculator");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                out.writeInt(choice);
                out.flush();
                switch (choice) {
                    case 3:
                        arithmeticCalculator(scanner, in, out);
                        break;
                    case 4:
                        trigonometryCalculator(scanner, in, out);
                        break;
                    case 5:
                        System.out.println(in.readUTF());
                        running = false;
                        break;
                    default:
                        System.out.println(in.readUTF());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private static void arithmeticCalculator(
            Scanner scanner,
            DataInputStream in,
            DataOutputStream out) throws IOException {
        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();
        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        String operator = scanner.next();
        out.writeDouble(num1);
        out.writeDouble(num2);
        out.writeUTF(operator);
        out.flush();
        System.out.println("Server: " + in.readUTF());
    }
    private static void trigonometryCalculator(
            Scanner scanner,
            DataInputStream in,
            DataOutputStream out) throws IOException {
        System.out.print("Enter function (sin/cos/tan): ");
        String function = scanner.next();
        System.out.print("Enter angle in degrees: ");
        double angle = scanner.nextDouble();
        out.writeUTF(function);
        out.writeDouble(angle);
        out.flush();
        System.out.println("Server: " + in.readUTF());
    }
}
