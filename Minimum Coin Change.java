/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    int[] coins ={9,6,5,1};
	    int  v=30;
	    int[][] dp = new int[coins.length][v+1];
	    for(int[] i : dp){
	        Arrays.fill(i,-1);
	    }
		System.out.println(help(coins,0,0,v,dp));
	}
	static int help(int[] arr,int i,int sum,int v,int[][] dp) {
	    if(i>=arr.length || sum> v) return 10000; //Integer.MAX_VALUE;
	    if(sum==v) return 0;
	    if(dp[i][sum]!=-1) return dp[i][sum];
	    int p = 1+help(arr,i,sum+arr[i],v,dp);
	    int np = help(arr,i+1,sum,v,dp);
	return dp[i][sum] = Math.min(p,np);
	    
	}
}