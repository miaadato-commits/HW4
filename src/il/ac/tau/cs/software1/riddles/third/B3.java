package il.ac.tau.cs.software1.riddles.third;

public class B3 extends A3 {

    public B3(String s) {
        super(s);
    }

    @Override
    public String getMessage() {
        return this.s;
    }

    @Override
    public void foo(String str) throws Exception {
        B3 b = new B3(str);
        if (str.equals(this.s)){
			throw b;
		}

    }
	
}