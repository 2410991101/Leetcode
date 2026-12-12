class Solution {
    public int compress(char[] arr) {
       int index = 0,i=0;
       while(i<arr.length){
        char ch = arr[i];
        int count = 0;
        while(i<arr.length && arr[i]==ch){count++;i++;}
        arr[index++]=ch;
        if(count>1){
            String s = String.valueOf(count);
            for(int j=0;j<s.length();j++){
                arr[index++]=s.charAt(j);
            }
        }
       } 
       return index;
    }
}