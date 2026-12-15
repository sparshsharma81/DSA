public class Replace_all_digits_with_characters{
    private char replacing(char c , int s){
        int ab = (int)c - 97;

      
        ab +=s;
        ab+=97;
        
      
        return (char)ab;
    }
    
    public String replaceDigits(String s) {
        StringBuilder st= new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2 !=0){
            int ab = s.charAt(i) -'0';
            
            ab = ab % 26;
            st.append(replacing(s.charAt(i-1),ab));
            }
            if(i%2 ==0){
                st.append(s.charAt(i));
                
            }
        }
        return st.toString();
    }
}