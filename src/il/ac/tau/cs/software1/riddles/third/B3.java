package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {

	public B3(String message) {
		super(message);
	}

	@Override
	public void foo(String message) throws B3 {
		throw this;
	}

	@Override
	public String getMessage() {
		return s;
	}
}