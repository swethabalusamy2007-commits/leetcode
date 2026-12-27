class Solution {
    public String convertToTitle(int columnNumber) {
        String res="";
        while(columnNumber>0){
            int num=columnNumber-1;
            int rem=num%26;
            char ch=(char)('A'+rem);
            res+=ch;
            columnNumber=num/26;
        }
       String rev="";
       for(int i=res.length()-1;i>=0;i--){
        rev+=res.charAt(i);
       }
       return rev;
    }
}