// Write a program for error detection and correction for 7/8 bits ASCII codes using Hamming Codes or CRC. Demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode

#include <iostream>
#include <string>
using namespace std;

int main() {
    string data;
    if (!(cin >> data) || (data.size() != 7 && data.size() != 8) ||
        data.find_first_not_of("01") != string::npos) {
        cerr << "Enter 7 or 8 binary digits.\n";
        return 1;
    }

    int h[13] = {0};
    int n = data.length() + 4;
    int j = 0, error = 0, pos;

    // Insert data bits
    for (int i = 1; i <= n; i++) {
        if (i != 1 && i != 2 && i != 4 && i != 8)
            h[i] = data[j++] - '0';
    }

    // Calculate parity bits
    for (int p = 1; p <= n; p *= 2)
        for (int i = 1; i <= n; i++)
            if (i & p)
                h[p] ^= h[i];

    cout << "Hamming Code: ";
    for (int i = 1; i <= n; i++)
        cout << h[i];

    // Introduce error
    cout << "\nEnter error position: ";
    if (!(cin >> pos))
        return 1;
    if (pos >= 1 && pos <= n)
        h[pos] ^= 1;

    // Detect error
    for (int i = 1; i <= n; i++)
        if (h[i])
            error ^= i;

    cout << "Error position: " << error;

    // Correct error
    if (error > 0 && error <= n)
        h[error] ^= 1;

    cout << "\nCorrected Code: ";
    for (int i = 1; i <= n; i++)
        cout << h[i];
}
