class ReplaceAllDigitswithCharacters{
   public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=1;i<s.length();i=i+2){
            char ch=s.charAt(i-1);
            sb.append(ch);
            char num=s.charAt(i);
            int addednum=num-'0';
            char newchar=(char)(ch+addednum);
            sb.append(newchar);
        }
        if (s.length() % 2 != 0) {
            sb.append(s.charAt(s.length() - 1));
        }
        return sb.toString();
    }
}