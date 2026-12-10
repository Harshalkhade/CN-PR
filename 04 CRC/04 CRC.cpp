// Write a program for error detection and correction using  CRC. Demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode

#include <iostream>
#include <string>
using namespace std;

int main()
{
    string data, temp, code, received;
    string gen = "1011";

    cout << "Enter data: ";
    if (!(cin >> data) || data.find_first_not_of("01") != string::npos) {
        cerr << "Enter binary digits.\n";
        return 1;
    }

    temp = data + "000";

    // Sender side
    for(size_t i = 0; i < data.length(); i++)
    {
        if(temp[i] == '1')
        {
            for(int j = 0; j < 4; j++)
            {
                if(temp[i+j] == gen[j])
                    temp[i+j] = '0';
                else
                    temp[i+j] = '1';
            }
        }
    }

    code = data + temp.substr(data.length());

    cout << "Codeword: " << code << endl;

    cout << "Enter received data: ";
    if (!(cin >> received) || received.size() != code.size() ||
        received.find_first_not_of("01") != string::npos) {
        cerr << "Enter a binary word with the same length as the codeword.\n";
        return 1;
    }

    temp = received;

    // Receiver side
    for(size_t i = 0; i < data.length(); i++)
    {
        if(temp[i] == '1')
        {
            for(int j = 0; j < 4; j++)
            {
                if(temp[i+j] == gen[j])
                    temp[i+j] = '0';
                else
                    temp[i+j] = '1';
            }
        }
    }

    if(temp.substr(data.length()) == "000")
    {
        cout << "ACK: No error detected";
    }
    else
    {
        cout << "NACK: Error detected" << endl;
        cout << "Retransmitted data: " << code;
    }

    return 0;
}
