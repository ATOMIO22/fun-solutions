/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.*;
public class Main
{
	public static void main(String[] args) {
	    int[] coins ={3,34,4,12,5,2};
	   int tar = 9;
	    boolean[][] dp = new boolean[coins.length][tar+1];
	    boolean[][] vis = new boolean[coins.length][tar+1];
	    
	   // for(int[] i : dp){
	   //     Arrays.fill(i,-1);
	   // }
		System.out.println(help(0,0,coins,dp,tar,vis));
	}
	static boolean help(int i,int sum,int[] arr,boolean[][] dp,int t,boolean[][] vis){
	    if(i==arr.length || sum>t) return false;
	    if(sum==t) return true;
	    if(vis[i][sum]) return dp[i][sum];
	    vis[i][t] = true;
	    return dp[i][sum] = (help(i+1,sum+arr[i],arr,dp,t,vis) || 
	    help(i+1,sum,arr,dp,t,vis)); 
	}

}