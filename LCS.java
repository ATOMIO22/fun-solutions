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
		String s1 ="abcde";
		String s2 ="dehgh";
		int[][] dp = new int[s1.length()][s2.length()];
		for(int[] r: dp) {
			Arrays.fill(r,-1);
		}
		System.out.println(help(s1,s2,0,0,dp));
	}
	static int help(String s1,String s2,int i,int j,int[][] dp) {
		if(i>=s1.length() || j>=s2.length()) return 0;
		if(dp[i][j]!=-1) return dp[i][j];
		if(s1.charAt(i)==s2.charAt(j)) {
			return dp[i][j] = 1+help(s1,s2,i+1,j+1,dp);
		}
		return dp[i][j] = Math.max(help(s1,s2,i+1,j,dp),help(s1,s2,i,j+1,dp));
	}
}