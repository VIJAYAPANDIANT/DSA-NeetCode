class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
      Map<String,List<String>> a=new HashMap<>(); //eg "aet" → [eat, tea, ate]
      for(String s:strs){  //input:["eat","tea","tan"],Then s becomes: eat → tea → tan
        char[] chararray=s.toCharArray(); //"eat" → ['e','a','t']
        Arrays.sort(chararray); //['e','a','t'] → ['a','e','t']
        String b=new String(chararray); //['a','e','t'] → "aet"
        a.putIfAbsent(b,new ArrayList<>()); //"aet" → []
        a.get(b).add(s); //"aet" → [eat, tea]
      }  
      return new ArrayList<>(a.values()); //[[eat, tea, ate], [tan, nat], [bat]]
    }
}
