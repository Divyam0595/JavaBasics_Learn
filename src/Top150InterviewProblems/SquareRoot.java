package Top150InterviewProblems;

public class SquareRoot {
    public static int mySqrt(int x) {
        int i=1;
        for(;i<=x/i;i++) {
            if (x / i == i)
                return i;
        }
            return i-1;
    }

    public static int mySqrt_BinarySearch(int x) {
       int start=1;int end= x;int mid=-1;

       while(start<=end){
           mid= start+ (end-start)/2;
           if(mid*mid==x)return mid;
           else if ((long)mid*mid>(long)x) {
               end= mid-1;
           }
           else {
               start=mid+1;
           }
       }
       return (int)end;
    }

    public static void main(String[] args) {
       // System.out.println(mySqrt(8));
        System.out.println(mySqrt_BinarySearch(82));


    }


}
