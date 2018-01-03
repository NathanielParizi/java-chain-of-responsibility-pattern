public class PatternTest extends ChainofResponsibilityExample {
    public static void main(String[] args) throws Exception {
        Handler h = support();
        assert h.resolve("password").equals("Help desk");
        assert h.resolve("invoice").equals("Billing");
        assert h.resolve("other").equals("unassigned");
        System.out.println("Tests passed");
    }
}
