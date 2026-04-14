import java.util.Arrays;

public class Changevalue {
    public static void main(String[] args) {
    int [] arr={1,8,7,9,3};
    change(arr);
    System.out.println(Arrays.toString(arr));
    }
    static void change(int[] nums) {
        nums[3]=34;
    }
}