class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, ArrayList<String>> anagrams = new HashMap<>();
        for (int i = 0; i < strs.length; i++){
            String currString = strs[i];
            char[] chars = currString.toCharArray();
            Arrays.sort(chars);
            String sorted = new String(chars);
            if(anagrams.containsKey(sorted)){
                ArrayList<String> anaList = anagrams.get(sorted);
                anaList.add(currString);
            }else{
                ArrayList<String> anagramList = new ArrayList<>();
                anagramList.add(currString);
                anagrams.put(sorted,anagramList);
            }
        }
        return new ArrayList<>(anagrams.values());
        
    }
}
