#include <bits/stdc++.h>
using namespace std;

int main() {
	// your code goes here
    int t;
    cin>>t;
    while(t--){
        long long n;
        cin>>n;
        string s;
        cin>>s;
        long long x=0;
        long long a[3]={1,0,0};
        long long x1=0;
        for(int i=1;i<n;i++){
            if(s[i-1]!=s[i]){
                x1++;
            }
            x+=a[(x1+2)%3];
            a[x1%3]++;
        }
        cout<<n*(n+1)/2-x<<endl;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna