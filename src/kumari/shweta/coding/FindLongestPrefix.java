package kumari.shweta.coding;

/*Write a function to find the longest common prefix string amongst an array of strings.
        If there is no common prefix, return an empty string "".

        Example 1:
        Input: strs = ["flower","flow","flight"]
        Output: "fl"
        Example 2:
        Input: strs = ["dog","racecar","car"]
        Output: ""
        Explanation: There is no common prefix among the input string
        */
public class FindLongestPrefix {

    private static void findLongestPrefix(String[] str) {

        String word=str[0];
        String currCommon="";
        for(int i=1;i<str.length;i++){
            String nextWord=str[i];
            int range=word.length()<nextWord.length()?word.length():nextWord.length();
            for(int k=0;k<range;k++){
                if(word.charAt(k)==nextWord.charAt(k)){
                    currCommon=currCommon+word.charAt(k);
                } else {
                    break;
                }
            }
            word=currCommon;
            currCommon="";
        }
        System.out.println(word);
    }
    public static void main(String[] args) {
        String[] str = {"flower", "flow", "flight"};  //O/P --fl
        String[] str1={"air","car"};
        findLongestPrefix(str);
    }


}
