package ComplexityAnalysis;

public class FindMaxAndMin {

    static void Task1(){
        int[] arr = {-1, 5, 8, 0, -2, 9, 11, -6};
        int maxNum = arr[0];
        int minNum = arr[0];

        for (int i=0; i < arr.length; i++){
            if(maxNum < arr[i]){
                maxNum = arr[i];
            }
            if(minNum > arr[i]){
                minNum = arr[i];
            }
        }
        System.out.println("Maximum Number: "+maxNum);
        System.out.println("Minimum Number: "+minNum);
    }
    public static void main (String[] args){
        Task1();
    }
}
