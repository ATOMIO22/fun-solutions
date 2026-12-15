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
		int[] arr ={10,9,2,5,3,7,101,18};
			int[][] dp = new int[arr.length][arr.length+1];
		for(int[] r: dp) {
			Arrays.fill(r,-1);
		}
		System.out.println(help(0,-1,arr,dp));
	}
	static int help(int i,int prev,int[] arr,int[][] dp){
	    if(i==arr.length){
	        return 0;
	    }
	    if(prev !=-1 && dp[i][prev+1] != -1) return dp[i][prev+1];
	     int take =0;
	    if(prev ==-1 || arr[i]>arr[prev]){
	        take = 1+help(i+1,i,arr,dp);
	    }
	  int notTkke = help(i+1,prev,arr,dp);
	  return dp[i][prev+1] = Math.max(take,notTkke);
	}
}