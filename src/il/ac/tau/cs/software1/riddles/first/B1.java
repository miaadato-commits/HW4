package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {
    private C1 c = new C1(); 
    @Override
    protected String foo() {
        String almostC = c.foo();
        String wantedC = almostC.substring(0,almostC.length()-1);
        return wantedC;
    }
}
