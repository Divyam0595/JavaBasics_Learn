package Recursion;

import java.util.ArrayList;
import java.util.List;

public class PrintSubsequence {

    public static void main(String[] args) {
        int[] arr = { 3, 1, 2 };
        ArrayList<Integer> list = new ArrayList<>();
        List<List<Integer>> result=new ArrayList<>();
        printSub(0, arr, list,result);
    }
    public static void printSub(int i ,int[] arr,ArrayList<Integer> list, List<List<Integer>> result){
        if(i==arr.length){
            result.add(new ArrayList<>(list));
            return;
        }
        list.add(arr[i]);
        printSub(i+1,arr,list,result);
        list.remove(list.size()-1);
        printSub(i+1,arr,list,result);


    }
}
