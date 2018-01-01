public class PatternTest extends CompositeExample {
    public static void main(String[] args) throws Exception {
        assert new Directory().bytes() == 0;
        assert new Directory(new File(5), new Directory(new File(7))).bytes() == 12;
        System.out.println("Tests passed");
    }
}
