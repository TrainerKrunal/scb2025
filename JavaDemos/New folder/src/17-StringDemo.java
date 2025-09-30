
public class StringDemo
{
	
	public static void main(String[] args)
	{
		
		String s="Standard Chartered";
		System.out.println(s);
		
		//concat
		
		String s1=s.concat(" Bank");
		System.out.println(s1);
		String s2=s+" Bank";
		System.out.println(s2);
		
		//Length
		int l1=s.length();
		int l2=s1.length();
		
		System.out.println(l1+"--"+l2);
		
		//Equals
		String x="standard chartered";
		
		System.out.println(s.equals(x));
		System.out.println(s.equalsIgnoreCase(x));
		
		// Trim and Empty checks
		
		String s3="   Standard Chartered   ";
		System.out.println(s3);
		String s4=s3.trim();
		System.out.println(s4);
		
		String s5="";
		System.out.println(s5.isEmpty());
		
		// Index of and char at
		
		char c=s.charAt(3);
		System.out.println(c);
		
		int i1=s.indexOf("d");
		System.out.println(i1);
		
		int i2=s.indexOf("d",5);
		System.out.println(i2);
		
		
		// Upper Case Lower Case
		
		String x1=x.toUpperCase();
		System.out.println(x1);
		
		String x2=x1.toLowerCase();
		System.out.println(x2);
		
		// Replace and Split
		
		String s6="Jxvx";
		System.out.println(s6);
		String s7=s6.replaceAll("x","a");
		System.out.println(s7);
		
		System.out.println(s1);
		String[] data=s1.split(" ");
		
		for(String z:data)
		{
			System.out.println(z);
		}
		System.out.println("Substring Starts Here--------");
		
		//Substring
		
		String z1=s.substring(9);
		System.out.println(z1);
		
		String z2=s.substring(0,5);
		System.out.println(z2);
		
		String z3=s.substring(11, 14);
		System.out.println(z3);
		
		//String Buffer
		
		StringBuffer sb=new StringBuffer("Standard Chartered");
		System.out.println(sb);
		sb.append(" Bank");
		System.out.println(sb);

		
		
		
	}

}
