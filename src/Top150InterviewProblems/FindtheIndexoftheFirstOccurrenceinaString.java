package Top150InterviewProblems;

public class FindtheIndexoftheFirstOccurrenceinaString {
    public static void main(String args[]) {

        System.out.println(strStr("asder","sad"));
    }
    public static int strStr(String haystack, String needle) {
        return haystack.indexOf(needle);

    }
}
