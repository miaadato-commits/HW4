package il.ac.tau.cs.software1.riddles.second;

public class B2 extends A2 {
    private int num = 0;

    public B2() {
        super();
    }

    public B2(int num) {
        super();
        this.num = num;
    }

    public A2 getA(int number) {
        B2 b = new B2(number);
        return b;
    }
    @Override
    public String foo(String str) {
        int times = str.length()/(this.num + 1);
        String final_str = str.substring(0, times);
        return final_str;
    }
}
