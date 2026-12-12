class Solution {
    public boolean isPalindrome(String s) {
        //new string
        StringBuilder clean = new StringBuilder();

        //iterate through string
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            //if char is aphanumerical convert to lowercase
            if(Character.isLetterOrDigit(ch)) {
                clean.append(Character.toLowerCase(ch));
            }
        }

        String forward = clean.toString();
        String backward = clean.reverse().toString(); //reversed String
        
        
        //compare strings str and reversed string
        return forward.equals(backward);
    }
}
