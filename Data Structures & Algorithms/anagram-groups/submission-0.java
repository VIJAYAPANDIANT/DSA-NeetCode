class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
      Map<String,List<String>> a=new HashMap<>();
      for(String s:strs){
        char[] chararray=s.toCharArray();
        Arrays.sort(chararray);
        String b=new String(chararray);
        a.putIfAbsent(b,new ArrayList<>());
        a.get(b).add(s);
      }  
      return new ArrayList<>(a.values());
    }
}
