import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Main obj = new Main();
        int[] nums = {2, 2, 1};
        System.out.println(obj.singleNumber(nums));

    }
    public int singleNumber(int[] nums) {
        ArrayList<Integer> numsExist = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            if (!numsExist.contains(nums[i])) {
                numsExist.add(nums[i]);
            } else {
                numsExist.remove(Integer.valueOf(nums[i]));
            }
        }

        return numsExist.get(0);
    }
}