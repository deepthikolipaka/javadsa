import java.util.*;
public class Arrayexample {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        //Syntax for creation of Array 
        //datatype []variablename = new datatype[size]
        int [] a=new int[4];
        for(int i=0;i<a.length;i++){
            a[i]=in.nextInt();
        }
        //now its the third alternative to print values in array easily
        System.out.println(Arrays.toString(a));
        /*for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }*/ //it is the onw way of printing elements in an array using for loop
        //now we are going to do with for each loop
        /*for(int i:a){
            System.out.print(i+" ");
        }*/
    }
}
