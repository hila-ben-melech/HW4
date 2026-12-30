package il.ac.tau.cs.software1.riddles.fourth;

import java.util.Iterator;

public class B4 implements Iterator<String> {

    private String[] strings;
    private int k;
    private int counter = 0;

    public B4(String[] strings, int k) {
        this.strings = strings;
        this.k = k;
    }

    @Override
    public boolean hasNext() {
	    int len = strings.length * k;
        return counter < len;
    }

    @Override
    public String next() {
	String word = strings[counter % strings.length];
        counter++;
        return word;
    }

	
}
