// Write a program using TCP Berkeley socket primitives for wired /wireless network for following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode.
// Say Hello to Each other
// File transfer  \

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
                System.out.println("1. Say Hello");
                System.out.println("2. File Transfer");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                out.writeInt(choice);
                out.flush();
                switch (choice) {
                    case 1:
                        sayHello(scanner, in, out);
                        break;
                    case 2:
                        fileTransfer(scanner, in, out);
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
    private static void sayHello(
            Scanner scanner,
            DataInputStream in,
            DataOutputStream out) throws IOException {
        scanner.nextLine();
        System.out.print("Enter message: ");
        String message = scanner.nextLine();
        out.writeUTF(message);
        out.flush();
        System.out.println("Server: " + in.readUTF());
    }
    private static void fileTransfer(
            Scanner scanner,
            DataInputStream in,
            DataOutputStream out) throws IOException {
        scanner.nextLine();
        System.out.print("Enter file path: ");
        String filePath = scanner.nextLine();
        File file = new File(filePath);
        if (!file.isFile()) {
            out.writeUTF("");
            out.flush();
            System.out.println(in.readUTF());
            return;
        }
        out.writeUTF(file.getName());
        out.writeLong(file.length());
        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            while ((bytesRead = fis.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
            out.flush();
        }
        System.out.println("File sent successfully.");
        System.out.println("Server: " + in.readUTF());
    }
}
