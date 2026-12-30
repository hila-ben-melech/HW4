package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1{

    private C1 c1 = new C1();
    
    @Override
    public String foo() {
        String str = c1.foo();
        return str.substring(0, str.length() -1 );
    }
	
}
