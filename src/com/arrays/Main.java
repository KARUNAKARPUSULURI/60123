package com.arrays;

import java.util.Arrays;

public class Main {
	
//	public static boolean isSorted(int[] nums) { //1,2,1,3,4
//		for(int i = 1; i < nums.length; i++) {
//			if(nums[i] < nums[i - 1]) { //1 < 2
//				return false;
//			}
//		}
//		return true;
//	}
	
	public static boolean isDiagonal(int[][] nums) {
		
		int rows = nums.length;
		int cols = nums[0].length;
		
		int num = nums[0][0];
		
		if(rows == cols) {
			
			for(int i = 0; i < rows; i++) {
				for(int j = 0; j < cols; j++) {
					if(i == j && nums[i][j] != num) {
						return false;
					}
				}
			}
			
		}else {
			System.out.println("this is not a square");
		}
		
		return true;
	}
	
	public static void three(int[][] nums) {
		
		boolean isDiagonal = true;
		boolean isScalar = true;
		boolean isIdentity = true;
		
		int n = nums.length;
		
		for(int i = 0; i < n; i++) {
			for(int j = 0; j < n; j++) {
				if(i != j && nums[i][j] != 0) { //0 and 2 ->  true && 0
					isDiagonal = false;
					break;
				}
				if(i == j && nums[i][j] == 0) {
					isDiagonal = false;
					break;
				}
			}
		}
		
				
		if(isDiagonal) {
			System.out.println("it is a diagonal matrix");
			int num = nums[0][0];
			for(int i = 0; i < n; i++) {
				for(int j = 0; j < n; j++) {
					if(i == j && nums[i][j] != 1) {
						isIdentity = false;
					}
					if(i == j && nums[i][j] != num) {
						isScalar = false;
					}
				}
			}
		}else {
			System.out.println("not a diagonal matirx");
			isScalar = false;
			isIdentity = false;
		}
		
		if(isIdentity) {
			System.out.println("identity");
		}else if(isScalar) {
			System.out.println("scalar");
		}else {
			System.out.println("not a scalar or identity matrix");
		}
	}
	
	public static void main(String[] args) {
		
		int[][] nums = {
				{1,0,0},
				{0,0,0},
				{0,0,45}
		};
		three(nums);
//		System.out.println(isDiagonal(nums));
		
//		int[][] matrix1 = {
//				{1},
//				{2},
//				{3}
//		};
//		int[][] matrix2 = {
//				{4},
//				{5},
//				{6}
//		};
//		int rows = matrix1.length, cols = matrix1.length;
//		
//		int[][] res = new int[rows][cols];
//		
//		for(int i = 0; i < rows; i++) {
//			for(int j = 0; j < cols; j++) {
//				res[i][j] =  matrix1[i][0] * matrix2[j][0];
//			}
//		}
//		System.out.println(Arrays.deepToString(res));
		
//		int sum = 0; //4
//		
//		for(int i = 0; i < matrix1.length; i++) {
//			sum = sum + matrix1[i][0]*matrix2[i][0];
//		}
//		System.out.println(sum);
		
//		int[][] nums = {
//				{1,4},
//				{2,5},
//				{3,6}
//		};	
//	
//		int rows = nums[0].length;
//		int cols = nums.length;
//		
//		int[][] transpose = new int[rows][cols];
//		
//		for(int i = 0; i < cols; i++) {
//			for(int j = 0; j < rows; j++) {
//				transpose[j][i] = nums[i][j];
//			}
//		}
//		
//		System.out.println(Arrays.deepToString(transpose));
		
//		int[][] nums = {
//				{1,2,3},
//				{4,5,6}
//		};
//		
//		int rows = nums[0].length; //3
//		int cols = nums.length; //2
//		
//		int[][] transpose = new int[rows][cols];
//		
//		for(int i = 0; i < cols; i++) { //3
//			for(int j = 0; j < rows; j++) { //2
//				transpose[j][i] = nums[i][j];
//			}
//		}
//		System.out.println(Arrays.deepToString(transpose));
//		
//		int[][] nums = {
//			{1},
//			{2},
//			{3},
//			{4},
//			{5}
//		};
//		int rows = nums[0].length; //1
//		int cols = nums.length; //5
//		int[][] transpose = new int[rows][cols];
//		
//		for(int i = 0; i < cols; i++) {
//			for(int j = 0; j < rows; j++) {
//				transpose[j][i] = nums[i][j];
//			}
//		}
//		System.out.println(Arrays.deepToString(transpose));
//		int[][] nums = {
//				{1,2,3,4,5}
//		};
//		
//		int cols = nums.length; //1
//		int rows = nums[0].length; //5
//		
//		int[][] transpose = new int[rows][cols];
//		
//		for(int i = 0; i < cols ; i++) {
//			for(int j = 0; j < nums[i].length; j++) {
//				 transpose[j][i] = nums[i][j];
//			}
//		}
//		
//		System.out.println(Arrays.djeepToString(transpose));
		
		
//		boolean[] done = new boolean[nums.length];
//		
//		for(int i = 0; i < nums.length; i++) {
//			if(done[i]) {
//				continue;
//			}
//			int count = 1;
//			for(int j = i + 1; j < nums.length; j++) {
//				if(nums[i] == nums[j]) {
//					count++;
//					done[j] = true;
//				}
//			}
//			System.out.println(nums[i] + " " + count);
//		}
//		
//		int count=0;
//		for(int i=0;i<nums.length;i++) {
//			int k=nums[i];
//			for(int j=0;j<nums.length;j++) {
//				if(k==nums[j]) {
//					count++;
//				}
//			}
//			System.out.println(k+"count="+count);
//			count=0;
//		}
//		
		
//		int[] nums = {1,2,3,4,2};
//		System.out.println(isSorted(nums));
		
//		int[] nums = {2,5,3,1,7};
//		int[] res = new int[nums.length];
//		for(int i = 0; i < nums.length; i++) {
//			for(int j = i + 1; j < nums.length; j++) {
//				if(nums[i] > nums[j]) {
//					int temp = nums[i];
//					nums[i] = nums[j];
//					nums[j] = temp;
//				}
//			}
//		}
//		for(int i = 0; i < nums.length; i++) {
//			res[i] = nums[i];
//		}
//		System.err.println(Arrays.toString(nums));
//		System.err.println(Arrays.toString(res));
//		Arrays.sort(nums);
//		System.out.println(nums[nums.length - 2]);
//		int[] nums = {1,2,4,7,8,9,10};
//		int even = 0;
//		int odd = 0;
//		for(int i = 0; i < nums.length; i++) {
//			if(nums[i] % 2 == 0) {
//				even++;
//			}else {
//				odd++;
//			}
//		}
//		System.out.println(even);
//		System.out.println(odd);
//		int[] nums = {10, 30, 55, 23, 4, 12};
//		int min = nums[0]; //4
//		int max = nums[0]; //55
//		
//		for(int i = 0; i < nums.length; i++) { //12
//			if(nums[i] > max) {
//				max = nums[i];
//			}
//			if(nums[i] < min) {
//				min = nums[i];
//			}
//		}
//		
//		System.out.println(min);
//		System.out.println(max);
		
//		int[] nums = {1,2,3,4,5};
//		System.out.println(Arrays.toString(nums));
//		int i = 0;
//		int j = nums.length - 1;
//		while(i < j) {
//			int temp = nums[i];
//			nums[i] = nums[j];
//			nums[j] = temp;
//			
//			i++;
//			j--;
//		}
//		
//		System.out.println(Arrays.toString(nums));
	}

}



























