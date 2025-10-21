package Top150InterviewProblems;

public class LongestCommonPrefix {
    public static String longestCommonPrefix(String[] strs) {
        if (strs.length == 0 || strs == null) return "";
        String prefix = strs[0];
        for (String str : strs) {
            while (str.indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }

    public static String longestCommonSufix(String[] strs) {
        if (strs.length == 0 || strs == null) return "";
        String prefix = strs[0];
        for (String str : strs) {
            if(prefix==str.substring(str.indexOf(prefix)))
            prefix = str.substring(str.indexOf(prefix));
            else return "";
        }
        return prefix;
    }


    public static void main(String args[]) {

        // System.out.println(longestCommonPrefix(new String[]{"fl","aflow","flight"}));
        System.out.println(longestCommonSufix(new String[]{"er", "sinner", "hoperd"}));

    }

}
