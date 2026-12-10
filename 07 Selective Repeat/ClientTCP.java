// Write a program to simulate Selective Repeat Modes of Sliding Window Protocol in peer to peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode.

import java.net.*;
import java.io.*;
public class ClientTCP {
    public static void main(String args[]) throws Exception {
        Socket s = new Socket(args.length == 0 ? "127.0.0.1" : args[0], 3333);
        DataInputStream din =
        new DataInputStream(s.getInputStream());
        DataOutputStream dout =
        new DataOutputStream(s.getOutputStream());
        BufferedReader br =
        new BufferedReader(new InputStreamReader(System.in));
        String str = "";
        String str2 = "";
        while (!str.equals("stop")) {
            str = br.readLine();
            if (str == null) {
                str = "stop";
            }
            dout.writeUTF(str);
            dout.flush();
            if (str.equals("stop")) {
                break;
            }
            str2 = din.readUTF();
            System.out.println("Server says: " + str2);
        }
        dout.close();
        s.close();
    }
}
