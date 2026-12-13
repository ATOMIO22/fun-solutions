/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
		System.out.println("Hello World");
		int[][] arr = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};
		int[][] dp = new int[arr.length][arr[0].length];
		int[][] dp2 = new int[arr.length][arr[0].length];
		for(int[] a: dp) {
			Arrays.fill(a,-1);
		}

		System.out.println(check(arr,dp,0,0,2,2));
		System.out.println(tab(dp2,arr));
	}

	static int check(int[][] arr,int[][] dp,int i,int j,int desI,int desJ) {
		if(i>=arr.length || j>=arr[0].length) return  Integer.MAX_VALUE;
		if(dp[i][j]!=-1) return dp[i][j];
		if(i==desI && j==desJ) return arr[i][j];
		// return dp[i][j]
		int left= check(arr,dp,i+1,j,desI,desJ);
		int right =check(arr,dp,i,j+1,desI,desJ);
		return dp[i][j] =arr[i][j]+Math.min(left,right);
	}
	static int tab(int[][] dp,int[][] arr) {
		dp[arr.length-1][arr[0].length-1] = arr[arr.length-1][arr[0].length-1];
		for(int i=arr.length-1; i>=0; i--) {
			for(int j=arr[0].length-1; j>=0; j--) {
				if(i==arr.length-1 && j==arr[0].length-1) continue;
				int down = (i+1>=arr.length) ? Integer.MAX_VALUE : dp[i+1][j];
				int left = (j+1>=arr[0].length) ? Integer.MAX_VALUE : dp[i][j+1];
				dp[i][j] = arr[i][j]+Math.min(down,left);
			}
		}
		return dp[0][0];
	}
}