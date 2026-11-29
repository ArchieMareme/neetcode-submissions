class Solution {
    public boolean isAnagram(String s, String t) {
        //check length
        if(s.length() != t.length()) {
            return false;
        }

        //convert to char arrays 
        char[] Schar = s.toCharArray();
        char[] Tchar = t.toCharArray();
        
        //Sort
        Arrays.sort(Schar);
        Arrays.sort(Tchar);

        //check if they're equal
        return Arrays.equals(Tchar,Schar);

    }

}
