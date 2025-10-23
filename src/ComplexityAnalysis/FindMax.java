package ComplexityAnalysis;
import java.util.Arrays;
public class FindMax {

    static void task1() {

        int[] arr = {-1, 5, 8, 0, -2, 9, 11, -6};
        int maxNum = 0;

        for(int i=0; i < arr.length; i++){
            if(arr[i]>maxNum){
                maxNum = arr[i];
            }
        }
        System.out.println("Maximum Number: "+ maxNum);
    }

    public static void main(String[] args){
        task1();
    }
}
