package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String> {

	private final String[] strings;
	private int position;
	private int repetitionsLeft;

	public B4(String[] strings, int repetitions) {
		this.strings = strings;
		this.repetitionsLeft = strings.length == 0 ? 0 : repetitions;
	}

	@Override
	public boolean hasNext() {
		return repetitionsLeft > 0;
	}

	@Override
	public String next() {
		if (!hasNext()) {
			throw new NoSuchElementException();
		}

		String nextString = strings[position];
		position++;
		if (position == strings.length) {
			position = 0;
			repetitionsLeft--;
		}
		return nextString;
	}
}
