// Write a program using UDP Berkeley Sockets for wired/wireless network to enable file transfer (Script, Text, Audio and Video one file each) between two machines. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool in peer to peer mode.

import java.io.*;
import java.net.*;
public class UDPFilePeer {
    static final int PORT = 5000;
    static final int BUFFER_SIZE = 1024;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));
        while (true) {
            System.out.println("\n==============================");
            System.out.println(" UDP PEER-TO-PEER FILE APP");
            System.out.println("==============================");
            System.out.println("1. Send File");
            System.out.println("2. Receive File");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(br.readLine());
            if (choice == 1) {
                sendFile(br);
            } else if (choice == 2) {
                receiveFile();
            } else if (choice == 3) {
                System.out.println("Program terminated.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
    static void sendFile(BufferedReader br) throws Exception {
        System.out.print("Enter receiver IP: ");
        String receiverIP = br.readLine();
        System.out.print("Enter file path: ");
        String filePath = br.readLine();
        File file = new File(filePath);
        if (!file.isFile()) {
            System.out.println("File not found!");
            return;
        }
        DatagramSocket socket = new DatagramSocket();
        InetAddress receiver = InetAddress.getByName(receiverIP);
        // Send filename
        byte[] nameBytes = file.getName().getBytes();
        DatagramPacket namePacket = new DatagramPacket(
                nameBytes, nameBytes.length, receiver, PORT);
        socket.send(namePacket);
        System.out.println("Filename sent: " + file.getName());
        // Send file data
        FileInputStream fis = new FileInputStream(file);
        byte[] buffer = new byte[BUFFER_SIZE];
        int bytesRead;
        int packetNumber = 0;
        while ((bytesRead = fis.read(buffer)) != -1) {
            DatagramPacket packet = new DatagramPacket(
                    buffer, bytesRead, receiver, PORT);
            socket.send(packet);
            packetNumber++;
            System.out.println("Packet " + packetNumber +
                    " sent - " + bytesRead + " bytes");
        }
        socket.send(new DatagramPacket(new byte[0], 0, receiver, PORT));
        fis.close();
        socket.close();
        System.out.println("\nFile transfer completed.");
        System.out.println("Total packets sent: " + packetNumber);
    }
    static void receiveFile() throws Exception {
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            socket.setSoTimeout(30000);
            byte[] buffer = new byte[BUFFER_SIZE];
            System.out.println("\nWaiting for file...");
            System.out.println("Listening on UDP port " + PORT);
            // Receive filename
            DatagramPacket namePacket = new DatagramPacket(
                    buffer, buffer.length);
            socket.receive(namePacket);
            socket.connect(namePacket.getAddress(), namePacket.getPort());
            String fileName = new String(
                    namePacket.getData(), 0, namePacket.getLength());
            if (fileName.isEmpty() || fileName.contains("/") || fileName.contains("\\")
                    || fileName.contains(":") || fileName.equals(".") || fileName.equals("..")) {
                socket.close();
                throw new IOException("Invalid filename.");
            }

            System.out.println("Receiving: " + fileName);
            File directory = new File("received");
            if (!directory.exists()) {
                directory.mkdir();
            }
            File output = new File(
                    directory, "received_" + fileName);
            int packetNumber = 0;
            try (FileOutputStream fos = new FileOutputStream(output)) {
                while (true) {
                    DatagramPacket packet = new DatagramPacket(
                            buffer, buffer.length);
                    socket.receive(packet);
                    int length = packet.getLength();
                    if (length == 0) {
                        break;
                    }
                    fos.write(packet.getData(), 0, length);
                    packetNumber++;
                    System.out.println("Packet " + packetNumber +
                            " received - " + length + " bytes");
                }
            }
            System.out.println("\nFile received successfully.");
            System.out.println("Saved at: " +
                    output.getAbsolutePath());
            System.out.println("Total packets received: " +
                    packetNumber);
        }
    }
}
