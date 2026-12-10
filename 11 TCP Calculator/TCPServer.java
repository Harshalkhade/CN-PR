// Write a program using TCP Berkeley socket primitives for wired /wireless network for following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode.
// Calculator (Arithmetic)
// Calculator (Trigonometry)

import java.io.*;
import java.net.*;
public class TCPServer {
    private static final int PORT = 5000;
    public static void main(String[] args) {
        System.out.println("===== TCP SERVER =====");
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started.");
            System.out.println("Waiting for client on port " + PORT
                    + "...");
            try (Socket socket = serverSocket.accept()) {
                System.out.println("Client connected: "
                        + socket.getInetAddress());
                DataInputStream in =
                new
                DataInputStream(socket.getInputStream());
                DataOutputStream out =
                new
                DataOutputStream(socket.getOutputStream());
                boolean running = true;
                while (running) {
                    int choice = in.readInt();
                    switch (choice) {
                        case 3:
                            arithmeticCalculator(in, out);
                            break;
                        case 4:
                            trigonometryCalculator(in, out);
                            break;
                        case 5:
                            System.out.println("Client requested exit.");
                            out.writeUTF("Connection closed.");
                            out.flush();
                            running = false;
                            break;
                        default:
                            out.writeUTF("Invalid choice.");
                            out.flush();
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private static void arithmeticCalculator(
            DataInputStream in,
            DataOutputStream out) throws IOException {
        double num1 = in.readDouble();
        double num2 = in.readDouble();
        String operator = in.readUTF();
        double result;
        switch (operator) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 == 0) {
                    out.writeUTF("Error: Division by zero.");
                    out.flush();
                    return;
                }
                result = num1 / num2;
                break;
            default:
                out.writeUTF("Invalid arithmetic operator.");
                out.flush();
                return;
        }
        out.writeUTF("Result = " + result);
        out.flush();
    }
    private static void trigonometryCalculator(
            DataInputStream in,
            DataOutputStream out) throws IOException {
        String function = in.readUTF();
        double angle = in.readDouble();
        double radians = Math.toRadians(angle);
        double result;
        switch (function.toLowerCase()) {
            case "sin":
                result = Math.sin(radians);
                break;
            case "cos":
                result = Math.cos(radians);
                break;
            case "tan":
                result = Math.tan(radians);
                break;
            default:
                out.writeUTF("Invalid trigonometric function.");
                out.flush();
                return;
        }
        out.writeUTF(
                function + "(" + angle + " degrees) = " + result);
        out.flush();
    }
}

