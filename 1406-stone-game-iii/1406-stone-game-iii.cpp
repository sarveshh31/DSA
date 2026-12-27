class Solution {
public:
    int dp[50005][2];
    int rec(int person, int inx, vector<int>&arr,vector<int>&pref){
        int n=arr.size();
        if(inx==n){
            return 0;
        }
        if(dp[inx][person]!=-1) return dp[inx][person];
        if(person){
            int mn=1e9;
            for(int i=1;i<=3;i++){
                if(inx+i>n) break;
                mn=min(mn,rec(person^1,inx+i,arr,pref));
            }
            return dp[inx][person]=mn;
        }
        int mx=-1e9;
        for(int i=1;i<=3;i++){
            if(inx+i>n) break;
            mx=max(mx,rec(person^1,inx+i,arr,pref)+pref[inx+i]-pref[inx]);
        }
        return dp[inx][person]=mx;
    }
    string stoneGameIII(vector<int>& stoneValue) {
        int n=stoneValue.size();
        memset(dp,-1,sizeof(dp));
        vector<int>pref(n+1);
        for(int i=0;i<n;i++){
            pref[i+1]=pref[i]+stoneValue[i];
        }
        int mx=rec(0,0,stoneValue,pref);
        cout<<mx<<endl;
        if(2*mx> pref[n]){
            return "Alice";
        }
        else if(2*mx<pref[n]){
            return "Bob";
        }
        return "Tie";
    }
};