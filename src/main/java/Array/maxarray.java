package Array;

public class maxarray {
    public static void main(String[] args) {

     int [] number ={10,20,30};
     int max=0;

     for(int a=1; a< number.length; a++){
       if(number[a]>max){

           max=number[a];

       }
     }
        System.out.println("The maxmimum number is: " + max);

    }
}
