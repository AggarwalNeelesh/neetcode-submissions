class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hs = new HashMap<>();
        for(String s: strs){
            String x = findKey(s);
            List<String> l = hs.getOrDefault(x, new ArrayList<>());
            l.add(s);
            hs.put(x, l);
        }
        List<List<String>> ans = new ArrayList<List<String>>();
        for(List<String> l: hs.values()){
            ans.add(new ArrayList<>(l));
        }
        return ans;
    }
    private String findKey(String s){
        char a[] = new char[26];
        for(char c: s.toCharArray()){
            a[c-'a']++;
        }
        StringBuilder sbr = new StringBuilder("");
        for(int i=0;i<26;i++){
            if(a[i]==0)continue;
            char x = (char)('a'+i);
            sbr.append(x+""+a[i]+"-");
        }
        return sbr.toString();
    }
}
