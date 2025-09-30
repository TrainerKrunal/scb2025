
public class ArrayDemo {

	public static void main(String[] args) 
	{
		//Declare
		int[] iArray;
		
		//Construct
		iArray=new int[5];
		
		//Initialize
		iArray[0]=5;
		iArray[1]=10;
		iArray[2]=15;
		iArray[3]=20;
		iArray[4]=25;
		//iArray[5]=30; --> You can access only existing index
		
		//Fetch the length
		
		int l=iArray.length;
		
		//length returns the value of size.
		
		System.out.println("Len:"+l);
		
		//Iterate the array
		
		for(int i=0;i<l;i++)
		{
			int element=iArray[i];
			
			if(element%2==0)
			{
			System.out.println(element);
			}
		}
		
		System.out.println("REverse Order");
		
		for(int i=l-1;i>=0;i--) 
        {
            
            System.out.println(iArray[i]);
        }
		
		
		
		
	}

}
