
class Solution {
    public int compress(char[] chars) {

        int idx=0;
        int i=0;
        while(i<chars.length){
            char ch=chars[i];
            int count =0;
            while(i<chars.length && chars[i]==ch){
                count++;
                i++;
            }
            chars[idx++]=ch;
            if(count>1){
                String str=Integer.toString(count);
                for(char digit :str.toCharArray()){
                    chars[idx++]=digit;
                }
            }

        }
        return idx;
    }
}
