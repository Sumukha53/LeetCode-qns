class Solution {
    StringBuilder ans;
    public String decryptMessage(String s) {
        int n=s.length();
        ans=new StringBuilder();
        int i=0;
        StringBuilder chars=new StringBuilder();
        int num=0;
        while(i<n){
            if(s.charAt(i)>='a' && s.charAt(i)<='z')chars.append(s.charAt(i));
            else if(s.charAt(i)>='0' && s.charAt(i)<='9')num=num*10+(s.charAt(i)-'0');
            if(s.charAt(i)==' ' || i==n-1){
                addstr(chars,num);
                chars=new StringBuilder();
                num=0;
            }
            i++;
        }
        ans.deleteCharAt(ans.length()-1);
        return ans.toString();
    }
    private void addstr(StringBuilder chrs,int num){
        int n=chrs.length();
        for(int i=0;i<n;i++){
            ans.append((char)((chrs.charAt(i)-'a'+26-(num%26))%26+'a'));
        }
        ans.append(' ');
    }
}