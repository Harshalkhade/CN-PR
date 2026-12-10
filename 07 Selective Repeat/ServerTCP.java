// Write a program to simulate Selective Repeat Modes of Sliding Window Protocol in peer to peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode.

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
public class ServerTCP {
    public ServerTCP() {
    }
    public static void main(String[] var0) throws Exception {
        ServerSocket var1 = new ServerSocket(3333);
        System.out.println("Server started...");
        System.out.println("Waiting for client...");
        Socket var2 = var1.accept();
        System.out.println("Client connected!");
        DataInputStream var3 = new
        DataInputStream(var2.getInputStream());
        DataOutputStream var4 = new
        DataOutputStream(var2.getOutputStream());
        String var5 = "";
        while(!var5.equals("stop")) {
            var5 = var3.readUTF();
            System.out.println("Client says: " + var5);
            if (var5.equals("stop")) {
                break;
            }
            var4.writeUTF("Received: " + var5);
            var4.flush();
        }
        var3.close();
        var4.close();
        var2.close();
        var1.close();
        System.out.println("Server stopped.");
    }
}
