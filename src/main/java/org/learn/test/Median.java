package org.learn.test;


/*
Given two sorted arrays nums1 and nums2 of size m and n respectively,
return the median of the two sorted arrays.

Example 1:

Input: nums1 = [1,3], nums2 = [2]

Output: 2.00000

Explanation: merged array = [1,2,3] and median is 2.

Example 2:

Input: nums1 = [1,2], nums2 = [3,4]

Output: 2.50000

Explanation: merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.
 */
public class Median {

    public static void main(String[] args) {
        int arr1[] = {-2,1,2,};
        int arr2[] = {3,4};

        int[] arr = mergeSortedArray(arr1, arr2);
        int n = arr.length;
        if (n % 2 == 0) {
            System.out.println((double) (arr[n / 2] + arr[(n - 1) / 2]) / 2);
        } else
            System.out.println(arr[arr.length / 2]);
    }

     public static int[] mergeSortedArray(int[] arr1, int[] arr2) {
        int[] arr = new int[arr1.length+ arr2.length];

        int i=0, j=0;
        int n= arr1.length;
        int m = arr2.length;
        int k =0;
        while(i<n && j<m) {
            if(arr1[i]<arr2[j]) {
                arr[k] = arr1[i];
                i++;
                k++;
            }
            else{
                arr[k] = arr2[j];
                k++;
                j++;
            }
        }

         while (i < n) {
             arr[k] = arr1[i];
             i++;
             k++;
         }

         while (j < m) {
             arr[k] = arr2[j];
             j++;
             k++;
         }
         return arr;
     }
/*
Given a string s, return the longest palindromic substring in s.

Example 1:

Input: s = "babad"

Output: "bab"

Explanation: "aba" is also a valid answer.

Example 2:

Input: s = "cbbd"

Output: "bb"
 */
}
