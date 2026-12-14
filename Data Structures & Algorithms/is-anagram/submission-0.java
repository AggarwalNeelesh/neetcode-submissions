class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())return false;
        char a[] = new char[26];
        for(char c: s.toCharArray()){
            a[c-'a']++;
        }
        for(char c: t.toCharArray()){
            int x = c-'a';
            if(a[x]<=0)return false;
            a[x]--;
        }
        return true;
    }
}
