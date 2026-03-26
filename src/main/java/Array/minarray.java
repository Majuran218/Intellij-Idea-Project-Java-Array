package Array;

public class minarray {
    public static void main(String[] args) {

        int num [] = {10,20,30,40};
        int min=0;

        for(int a=1; a<num.length; a++){
            if (num[a] < min){
                min=num[a];
            }
        }
        System.out.println("The  min number is " + min);
    }
}
