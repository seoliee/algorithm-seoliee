import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[2 * n];
        for (int i = 0; i < 2 * n; i++) {
            nums[i] = sc.nextInt();
        }
        // Please write your code here.
        // 주어진 배열 오름차순 정렬
        Arrays.sort(nums);

        // 원소 2개의 합을 저장할 배열 생성
        int[] sums = new int[n];

        // nums 배열 순회하면서 2개의 값의 합 저장
        for (int i = 0; i < n; i++) {
            sums[i] = nums[i] + nums[2 * n - 1 - i];
        }

        // sums 배열 오름차순 정렬
        Arrays.sort(sums);

        // 가장 마지막 값 (최댓값) 출력
        System.out.println(sums[n - 1]);
    }
}