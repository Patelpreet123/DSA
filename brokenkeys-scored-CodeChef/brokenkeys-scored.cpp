#include <bits/stdc++.h>
using namespace std;

int main() {
	// your code goes here
    int t;
    cin>>t;
    while(t--){
        int n;
        cin>>n;
        string s;
        cin>>s;
        int a[26]={0};
        int i=0;
        while(i<n){
            int j=i;
            while(j<n&&s[i]==s[j]){
                j++;
            }
            if((j-i)%2==1){
                a[s[i]-'a']=1;
            }
            i=j;
        }
        string s1;
        for(int i=0;i<26;i++){
            if(a[i]==0){
                s1=s1+(char)('a'+i);
            }
        }
        cout<<s1<<endl;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna