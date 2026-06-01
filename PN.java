import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		  Scanner data = new Scanner(System.in);
		  int num = data.nextInt();
		  
		if(num>0)
		{
		    System.out.println("positive");
		}
		else if (num == 0) {
		    System.out.println("neutral");
		}
		else{
		    System.out.println("negative");
		}

	}
}
