package il.ac.tau.cs.software1.riddles.fourth;
import java.util.Iterator;
import java.util.NoSuchElementException;


public class B4 implements Iterator<String>{
    private String [] strings;
    private int k;
    private int index;
    private int j;
    public B4(String [] strings, int k) {
        this.strings = strings;
        this.k = k;
        this.index = 0;
        this.j = 0;
    }
    @Override
    public boolean hasNext() {
        return this.index < this.strings.length;
    }

    @Override
    public String next() {
        if(!hasNext()) {
            throw new NoSuchElementException();
        }
        String curr = this.strings[index];
        if (j<k -1 && index == this.strings.length-1) {
            index = 0;
            j++;
        }
        else{
            index++;
        }
        return curr;
    }
	
}
