import java.io.*;
class Palindrom
{
	public static void main(String args[])
	throws IOException
	{
		BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter a String : ");
		String s1=br.readLine();
		String temp=s1;
	StringBuffer sb=new StringBuffer(s1);
		sb.reverse();
		s1=sb.toString();
		if(temp.equalsIgnoreCase(s1))
		{
			System.out.println("The String is a Palindrome " );
		}
		else
		{
			System.out.println("The String is not a Palindrome");
		}
	}
	
}