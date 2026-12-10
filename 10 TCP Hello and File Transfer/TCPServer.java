// Write a program using TCP Berkeley socket primitives for wired /wireless network for following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode.
// Say Hello to Each other
// File transfer  \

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
                        case 1:
                            String clientMessage = in.readUTF();
                            System.out.println("Client says: " +
                                    clientMessage);
                            out.writeUTF(
                            "Hello Client! Message received by Server.");
                            out.flush();
                            break;
                        case 2:
                            receiveFile(in, out);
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
    private static void receiveFile(DataInputStream in, DataOutputStream out)
    throws IOException {
        String fileName = in.readUTF();
        if (fileName.isEmpty()) {
            out.writeUTF("File not found.");
            out.flush();
            return;
        }
        if (fileName.contains("/") || fileName.contains("\\") || fileName.contains(":")
                || fileName.equals(".") || fileName.equals("..")) {
            throw new IOException("Invalid filename.");
        }
        long fileSize = in.readLong();
        if (fileSize < 0) throw new IOException("Invalid file size.");
        File outputFile = new File("received_" + fileName);
        try (FileOutputStream fos = new
                FileOutputStream(outputFile)) {
            byte[] buffer = new byte[4096];
            long totalReceived = 0;
            while (totalReceived < fileSize) {
                int bytesToRead =
                (int) Math.min(buffer.length,
                        fileSize - totalReceived);
                int bytesRead =
                in.read(buffer, 0, bytesToRead);
                if (bytesRead == -1) {
                    throw new EOFException(
                    "Connection closed during file transfer.");
                }
                fos.write(buffer, 0, bytesRead);
                totalReceived += bytesRead;
            }
        }
        System.out.println("File received: " +
                outputFile.getName());
        System.out.println("File size: " + fileSize + " bytes");
        out.writeUTF("File received successfully by Server.");
        out.flush();
    }
}

