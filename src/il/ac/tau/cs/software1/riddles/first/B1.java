package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {
    public String foo() {
        String withExtraDigit = new C1().foo();
        return withExtraDigit.substring(0, withExtraDigit.length() - 1);
    }
	
}