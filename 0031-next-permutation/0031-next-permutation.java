class Solution {
    public void nextPermutation(int[] num) {
        int n=num.length, pivot=-1;
        for(int i=n-2;i>=0;i--){
            if(num[i] < num[i+1]){
                pivot=i;
                break;
            }
        }
        if(pivot==-1){
                Arrays.sort(num);
                return;
            
        }
        for(int i=n-1;i>pivot;i--){
            if(num[i]>num[pivot]){
                int temp=num[i];
                num[i]=num[pivot];
                num[pivot]= temp;
                break;
            }
        }
        int s=pivot+1;
        int j=n-1;
        while(s<=j){
            int temp=num[s];
            num[s]=num[j];
            num[j]=temp;
            s++;
            j--;
        }
       
    }
}