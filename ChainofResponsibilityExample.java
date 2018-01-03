import java.util.function.Predicate;

public class ChainofResponsibilityExample {
    static class Handler {
        final String team;
        final Predicate<String> accepts;
        final Handler next;

        Handler(String team, Predicate<String> accepts, Handler next) {
            this.team = team;
            this.accepts = accepts;
            this.next = next;
        }

        String resolve(String ticket) {
            if (accepts.test(ticket)) return team;
            return next == null ? "unassigned" : next.resolve(ticket);
        }
    }
    static Handler support() {
        Handler billing = new Handler("Billing", "invoice"::equals, null);
        return new Handler("Help desk", "password"::equals, billing);
    }

    public static void main(String[] args) throws Exception {
        System.out.println(support().resolve("invoice"));
    }
}
