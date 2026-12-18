package com.training.dsa;

import java.lang.reflect.Array;
import java.util.*;
import java.util.stream.Collectors;

public class DSAQuestions {

    public static int[] twoSum(int[] nums, int target){
        Map<Integer, Integer> map = new HashMap();
        for(int i=0; i<nums.length; i++){ // i=1
            int need = target - nums[i]; // 9-7 = 2
            if(map.containsKey(need)) return new int[]{map.get(need), i}; // [0, 1]
            map.put(nums[i], i); // ["2:0"]
        }
        return new int[]{};
    }

    public static int[] twoSumBrute(int[] nums, int target){
        for(int i=0; i<nums.length; i++){
            for(int j=i+1; j<nums.length; j++){
                if(nums[i] + nums[j] == target){
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

    public static int maxSubArray(int[] a){
        int cur=a[0], max=a[0];
        for(int i=1; i<a.length; i++){
            cur = Math.max(a[i], cur + a[i]);
            max = Math.max(cur, max);
        }
        return max;
    }

    public static int maxSubArrayBrute(int [] a){
        Integer max = Integer.MIN_VALUE;
        for(int i=0; i<a.length; i++){
            int sum=0;
            for(int j=i; j<a.length; j++){
                sum += a[j];
                max = Math.max(sum, max);
            }
        }
        return max;
    }

    public static void moveZerosRightBrute(int[] nums){
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[count++]=nums[i];
            }
        }
        while(count<nums.length){
            nums[count++]=0;
        }
        System.out.println(Arrays.toString(nums));
    }

    public static void moveZerosRight(int[] nums){
        int count=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]!=0){
                int t = nums[i];
                nums[i] = nums[count];
                nums[count] = t;
                count++;
            }
        }
        System.out.println(Arrays.toString(nums));
    }

    public static void moveZeroLeftBrute(int[] nums){
        int count=nums.length-1;
        for(int i=nums.length-1; i>=0; i--){
            if(nums[i]!=0){
                nums[count--] = nums[i];
            }
        }
        while (count>0){
            nums[count--] = 0;
        }
        System.out.println(Arrays.toString(nums));
    }

    public static void moveZeroLeft(int[] nums){
        int count=nums.length-1;
        for(int i=nums.length-1; i>=0; i--){
            if(nums[i]!=0){
                int t = nums[i];
                nums[i] = nums[count];
                nums[count]=t;
                count--;
            }
        }
        System.out.println(Arrays.toString(nums));
    }

    public static void mergeTwoArray(int[] arr_1, int[] arr_2){
        int [] merge = new int[arr_1.length + arr_2.length];

        for(int i=0; i<arr_1.length; i++){
            merge[i] = arr_1[i];
        }
        for(int j=0; j<arr_2.length; j++){
            merge[arr_1.length+j] = arr_2[j];
        }
        System.out.println(Arrays.toString(merge));
    }

    public static int removeDuplicateFromSortedArray(int [] nums){
        Set<Integer> set = new HashSet();
        for(int i : nums){
            set.add(i);
        }
        int size = set.stream().collect(Collectors.toSet()).size();
        return size;
    }

    public static void rotateArrays(int[] nums, int k){
        int n = nums.length;
        k = k % n;
        for (int i = 0; i < k; i++) {
            int last = nums[n - 1];
            for (int j = n - 1; j > 0; j--) {
                nums[j] = nums[j - 1];
            }
            nums[0] = last;
        }
    }

    public static void main(String[] args) {
//        System.out.println(Arrays.toString(twoSum(new int[]{2,7,11,15}, 9)));
//        System.out.println(Arrays.toString(twoSumBrute(new int[]{2,7,11,15}, 9)));
//        System.out.println(maxSubArray(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
//        System.out.println(maxSubArrayBrute(new int[]{-2,1,-3,4,-1,2,1,-5,4}));
//        moveZerosRight(new int[]{0, 1, 0, 3, 12});
//        moveZerosRightBrute(new int[]{0, 1, 0, 3, 12});
//        moveZeroLeftBrute(new int[]{0, 1, 0, 3, 12});
//        moveZeroLeft(new int[]{0, 1, 0, 3, 12});
//        mergeTwoArray(new int[]{1,2,3,4}, new int[]{5,6,7,8});
//        System.out.println(removeDuplicateFromSortedArray(new int[]{1,1,2,2,3}));
    }
}
