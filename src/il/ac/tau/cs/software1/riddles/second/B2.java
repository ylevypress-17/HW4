package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {

    private int repetitions;

    public A2 getA(int repetitions) {
        this.repetitions = repetitions + 1;
        return this;
    }

    @Override
    public String foo(String str) {
        return str.substring(0, str.length() / repetitions);
    }
	
}
