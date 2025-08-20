import org.sosy_lab.sv_benchmarks.Verifier;

import java.util.Random;
public class Main {
    public static int size = 1;
    public static void main(String[] args) {
        testConstructor();
        testAdd();
        testHasTouched();
    }

    public static void testConstructor() {
        IPageManagerContext v0 = nondetIPageManagerContext(2);
        RequestAdapterOrig o = new RequestAdapterOrig(v0);
        Verifier.assume(cex_harness(o));
        RequestAdapterNew n = new RequestAdapterNew(v0);
        assert(check(o, n));
    }

    public static void testAdd() {
        RequestAdapterOrig o = nondetRequestAdapterOrig(1);
        RequestAdapterNew n = nondetRequestAdapterNew(1);
        Verifier.assume(check(o, n));
        List<IManageablePage> v0 = nondetList_IManageablePage(1);
        o.add(v0);
        Verifier.assume(cex_harness(o));
        n.add(v0);
        assert(check(o, n));
    }

    public static void testHasTouched() {
        RequestAdapterOrig o = nondetRequestAdapterOrig(1);
        RequestAdapterNew n = nondetRequestAdapterNew(1);
        Verifier.assume(check(o, n));
        IManageablePage v0 = nondetIManageablePage(1);
        boolean r0 = o.hasTouched(v0);
        Verifier.assume(cex_harness(o));
        boolean r1 = n.hasTouched(v0);
        assert(check(o, n));
        assert r0 == r1;
    }

    public static IPageManagerContext nondetIPageManagerContext(int depth) {
        DefaultPageManagerContext r = new DefaultPageManagerContext();
        return r;
    }

    public static IManageablePage nondetIManageablePage(int depth) {
        return new DefaultManageablePage(Verifier.nondetBoolean(), Verifier.nondetBoolean(), Verifier.nondetInt(), Verifier.nondetBoolean());
    }

    public static List<IManageablePage> nondetList_IManageablePage(int depth) {
        List<IManageablePage> r = new List<>();
        if (Verifier.nondetBoolean()) {
            IManageablePage v0 = nondetIManageablePage(depth);
            r.add(v0);
        }
        return r;
    }

    public static Set<IManageablePage> nondetSet_IManageablePage(int depth) {
        Set<IManageablePage> r = new Set<>();
        if (Verifier.nondetBoolean()) {
            IManageablePage v0 = nondetIManageablePage(depth);
            r.add(v0);
        }
        return r;
    }

    public static RequestAdapterOrig nondetRequestAdapterOrig(int depth) {
        IPageManagerContext v0 = nondetIPageManagerContext(2);
        RequestAdapterOrig r = new RequestAdapterOrig(v0);
        int i = 0;
        while (i < depth) {
            if (Verifier.nondetBoolean()) {
                List<IManageablePage> v1 = nondetList_IManageablePage(1);
                r.add(v1);
            }
            i++;
        }
        return r;
    }

    public static RequestAdapterNew nondetRequestAdapterNew(int depth) {
        IPageManagerContext v0 = nondetIPageManagerContext(depth);
        List<IManageablePage> v1 = nondetList_IManageablePage(depth);
        Set<IManageablePage> v2 = nondetSet_IManageablePage(depth);
        return new RequestAdapterNew(v0, v1, v2);
    }

    public static boolean cex_harness(RequestAdapterOrig o) {
        RequestAdapterNew n = nondetRequestAdapterNew(2);
        return check(o, n);
    }



    public static boolean check(RequestAdapterOrig o, RequestAdapterNew n) {
        if (o.pages == null || n.pages == null || n.touchedPages == null) return false;
        if (!o.pages.equals(n.pages) || !o.context.equals(n.context)) return false;
        Set<IManageablePage> v0 = new Set<>();
        for (IManageablePage p : n.pages) {
            if (p.isTouched())
                v0.add(p);
        }
        return n.touchedPages.equals(v0);
    }
}