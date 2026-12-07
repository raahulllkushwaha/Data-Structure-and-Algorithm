class Solution {
public:
    int minimumBuckets(string hamsters) {
        int n = hamsters.size();
        int buckets = 0; 
        int i = 0;
        while(i < n){
            if(hamsters[i] == '.'){
                i += 1;
            } else if(i - 1 < n && hamsters[i+1] == '.'){
                buckets += 1;
                i += 3;
            } else if(i > 0 && hamsters[i-1] == '.'){
                buckets += 1;
                i += 1;
            } else{
                return -1;
            }
        }
        return buckets;
    }
    
};