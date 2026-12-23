#include <bits/stdc++.h>
using namespace std;

int main() {
	// your code goes here
    int t;
    cin>>t;
    while(t--){
        int a,b,d;
        cin>>a>>b>>d;
        int x=abs(a-b);
        if(x==d){
            cout<<x+1<<endl;
        }
        else if(x>d||(d-x)%2==1){
            cout<<0<<endl;
        }
        else{
            cout<<2<<endl;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna