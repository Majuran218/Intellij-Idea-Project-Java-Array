package Array;

public class sumarray {
    public static void main(String[] args) {
        int number [] = {10,20,30,40};
        int sum =0;

        for(int a =0; a<number.length; a++){
            sum +=number[a];

        }
        System.out.println("sum of the value is :" +sum );
    }
}
