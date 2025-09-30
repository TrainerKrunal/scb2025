
public class InheritanceRunner {

	public static void main(String[] args) 
	{
		Parent p=new Parent();
		p.m1();
		p.m2();
	//	p.m3(); --> Cannot call as Parent have no access to child methods
		
		Child c=new Child();
		c.m3();
		c.m4();
		c.display();
		//These two calls are allowed as Child know everything about parent
		c.m1();
		c.m2();
		
		
		

	}
	

}
