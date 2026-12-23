/*
TC:-O(n)
SC:-O(1)*/

class Solution {
    public boolean isAnagram(String s, String t) {
        int n1=s.length();
        int n2=t.length();
        int arr[]=new int[26];

        for(char ch:s.toCharArray()){
            arr[ch-'a']++;
        }

        for(char ch:t.toCharArray()){
            arr[ch-'a']--;
        }
        for(int i=0;i<26;i++){
            if(arr[i]!=0){
                return false;
            }
        }
        return true;
    }
}
