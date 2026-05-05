package nv;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;
import nv.y;

/* JADX INFO: compiled from: Query.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final y f55234k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final y f55235l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<y> f55236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<y> f55237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h0 f55238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<j> f55239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final pv.t f55240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f55241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f55242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f55243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final c f55244i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final c f55245j;

    /* JADX INFO: compiled from: Query.java */
    public enum a {
        LIMIT_TO_FIRST,
        LIMIT_TO_LAST
    }

    /* JADX INFO: compiled from: Query.java */
    private static class b implements Comparator<pv.h> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<y> f55246a;

        b(List<y> list) {
            boolean z11;
            Iterator<y> it = list.iterator();
            loop0: while (true) {
                z11 = false;
                while (it.hasNext()) {
                    z11 = (z11 || it.next().c().equals(pv.q.f61964b)) ? true : z11;
                }
            }
            if (!z11) {
                throw new IllegalArgumentException("QueryComparator needs to have a key ordering");
            }
            this.f55246a = list;
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(pv.h hVar, pv.h hVar2) {
            Iterator<y> it = this.f55246a.iterator();
            while (it.hasNext()) {
                int iA = it.next().a(hVar, hVar2);
                if (iA != 0) {
                    return iA;
                }
            }
            return 0;
        }
    }

    static {
        y.a aVar = y.a.ASCENDING;
        pv.q qVar = pv.q.f61964b;
        f55234k = y.d(aVar, qVar);
        f55235l = y.d(y.a.DESCENDING, qVar);
    }

    public b0(pv.t tVar, String str, List<j> list, List<y> list2, long j11, a aVar, c cVar, c cVar2) {
        this.f55240e = tVar;
        this.f55241f = str;
        this.f55236a = list2;
        this.f55239d = list;
        this.f55242g = j11;
        this.f55243h = aVar;
        this.f55244i = cVar;
        this.f55245j = cVar2;
    }

    public static b0 a(pv.t tVar) {
        return new b0(tVar, null);
    }

    private synchronized h0 k(List<y> list) {
        if (this.f55243h == a.LIMIT_TO_FIRST) {
            return new h0(h(), c(), e(), list, this.f55242g, i(), d());
        }
        ArrayList arrayList = new ArrayList();
        for (y yVar : list) {
            y.a aVarB = yVar.b();
            y.a aVar = y.a.DESCENDING;
            if (aVarB == aVar) {
                aVar = y.a.ASCENDING;
            }
            arrayList.add(y.d(aVar, yVar.c()));
        }
        c cVar = this.f55245j;
        c cVar2 = cVar != null ? new c(cVar.a(), this.f55245j.b()) : null;
        c cVar3 = this.f55244i;
        return new h0(h(), c(), e(), arrayList, this.f55242g, cVar2, cVar3 != null ? new c(cVar3.a(), this.f55244i.b()) : null);
    }

    public Comparator<pv.h> b() {
        return new b(g());
    }

    public String c() {
        return this.f55241f;
    }

    public c d() {
        return this.f55245j;
    }

    public List<j> e() {
        return this.f55239d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b0.class != obj.getClass()) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (this.f55243h != b0Var.f55243h) {
            return false;
        }
        return j().equals(b0Var.j());
    }

    public SortedSet<pv.q> f() {
        TreeSet treeSet = new TreeSet();
        Iterator<j> it = e().iterator();
        while (it.hasNext()) {
            for (i iVar : it.next().b()) {
                if (iVar.g()) {
                    treeSet.add(iVar.d());
                }
            }
        }
        return treeSet;
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        */
    public synchronized java.util.List<nv.y> g() {
        /*
            r6 = this;
            monitor-enter(r6)
            java.util.List<nv.y> r0 = r6.f55237b     // Catch: java.lang.Throwable -> L2e
            if (r0 != 0) goto L9b
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2e
            r0.<init>()     // Catch: java.lang.Throwable -> L2e
            java.util.HashSet r1 = new java.util.HashSet     // Catch: java.lang.Throwable -> L2e
            r1.<init>()     // Catch: java.lang.Throwable -> L2e
            java.util.List<nv.y> r2 = r6.f55236a     // Catch: java.lang.Throwable -> L2e
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L2e
        L15:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L2e
            if (r3 == 0) goto L30
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L2e
            nv.y r3 = (nv.y) r3     // Catch: java.lang.Throwable -> L2e
            r0.add(r3)     // Catch: java.lang.Throwable -> L2e
            pv.q r3 = r3.f55367b     // Catch: java.lang.Throwable -> L2e
            java.lang.String r3 = r3.c()     // Catch: java.lang.Throwable -> L2e
            r1.add(r3)     // Catch: java.lang.Throwable -> L2e
            goto L15
        L2e:
            r0 = move-exception
            goto L9f
        L30:
            java.util.List<nv.y> r2 = r6.f55236a     // Catch: java.lang.Throwable -> L2e
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L2e
            if (r2 <= 0) goto L4b
            java.util.List<nv.y> r2 = r6.f55236a     // Catch: java.lang.Throwable -> L2e
            int r3 = r2.size()     // Catch: java.lang.Throwable -> L2e
            int r3 = r3 + (-1)
            java.lang.Object r2 = r2.get(r3)     // Catch: java.lang.Throwable -> L2e
            nv.y r2 = (nv.y) r2     // Catch: java.lang.Throwable -> L2e
            nv.y$a r2 = r2.b()     // Catch: java.lang.Throwable -> L2e
            goto L4d
        L4b:
            nv.y$a r2 = nv.y.a.ASCENDING     // Catch: java.lang.Throwable -> L2e
        L4d:
            java.util.SortedSet r3 = r6.f()     // Catch: java.lang.Throwable -> L2e
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L2e
        L55:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L2e
            if (r4 == 0) goto L79
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L2e
            pv.q r4 = (pv.q) r4     // Catch: java.lang.Throwable -> L2e
            java.lang.String r5 = r4.c()     // Catch: java.lang.Throwable -> L2e
            boolean r5 = r1.contains(r5)     // Catch: java.lang.Throwable -> L2e
            if (r5 != 0) goto L55
            boolean r5 = r4.x()     // Catch: java.lang.Throwable -> L2e
            if (r5 != 0) goto L55
            nv.y r4 = nv.y.d(r2, r4)     // Catch: java.lang.Throwable -> L2e
            r0.add(r4)     // Catch: java.lang.Throwable -> L2e
            goto L55
        L79:
            pv.q r3 = pv.q.f61964b     // Catch: java.lang.Throwable -> L2e
            java.lang.String r3 = r3.c()     // Catch: java.lang.Throwable -> L2e
            boolean r1 = r1.contains(r3)     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L95
            nv.y$a r1 = nv.y.a.ASCENDING     // Catch: java.lang.Throwable -> L2e
            boolean r1 = r2.equals(r1)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L90
            nv.y r1 = nv.b0.f55234k     // Catch: java.lang.Throwable -> L2e
            goto L92
        L90:
            nv.y r1 = nv.b0.f55235l     // Catch: java.lang.Throwable -> L2e
        L92:
            r0.add(r1)     // Catch: java.lang.Throwable -> L2e
        L95:
            java.util.List r0 = java.util.Collections.unmodifiableList(r0)     // Catch: java.lang.Throwable -> L2e
            r6.f55237b = r0     // Catch: java.lang.Throwable -> L2e
        L9b:
            java.util.List<nv.y> r0 = r6.f55237b     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r6)
            return r0
        L9f:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> L2e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nv.b0.g():java.util.List");
    }

    public pv.t h() {
        return this.f55240e;
    }

    public int hashCode() {
        return (j().hashCode() * 31) + this.f55243h.hashCode();
    }

    public c i() {
        return this.f55244i;
    }

    public synchronized h0 j() {
        try {
            if (this.f55238c == null) {
                this.f55238c = k(g());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f55238c;
    }

    public String toString() {
        return "Query(target=" + j().toString() + ";limitType=" + this.f55243h.toString() + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b0(pv.t tVar, String str) {
        List list = Collections.EMPTY_LIST;
        this(tVar, str, list, list, -1L, a.LIMIT_TO_FIRST, null, null);
    }
}
