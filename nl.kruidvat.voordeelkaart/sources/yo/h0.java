package yo;

import io.r;
import io.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import ro.b;

/* JADX INFO: compiled from: POJOPropertyBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public class h0 extends u implements Comparable<h0> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final b.a f90979m = b.a.e("");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final boolean f90980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final to.q<?> f90981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final ro.b f90982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final ro.w f90983e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final ro.w f90984f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected g<yo.i> f90985g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected g<o> f90986h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected g<l> f90987i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected g<l> f90988j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected transient ro.v f90989k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected transient b.a f90990l;

    /* JADX INFO: compiled from: POJOPropertyBuilder.java */
    class a implements i<Class<?>[]> {
        a() {
        }

        @Override // yo.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Class<?>[] a(k kVar) {
            return h0.this.f90982d.h0(kVar);
        }
    }

    /* JADX INFO: compiled from: POJOPropertyBuilder.java */
    class b implements i<b.a> {
        b() {
        }

        @Override // yo.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b.a a(k kVar) {
            return h0.this.f90982d.S(kVar);
        }
    }

    /* JADX INFO: compiled from: POJOPropertyBuilder.java */
    class c implements i<Boolean> {
        c() {
        }

        @Override // yo.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Boolean a(k kVar) {
            return h0.this.f90982d.u0(kVar);
        }
    }

    /* JADX INFO: compiled from: POJOPropertyBuilder.java */
    class d implements i<e0> {
        d() {
        }

        @Override // yo.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e0 a(k kVar) {
            e0 e0VarD = h0.this.f90982d.D(kVar);
            return e0VarD != null ? h0.this.f90982d.E(kVar, e0VarD) : e0VarD;
        }
    }

    /* JADX INFO: compiled from: POJOPropertyBuilder.java */
    class e implements i<w.a> {
        e() {
        }

        @Override // yo.h0.i
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public w.a a(k kVar) {
            return h0.this.f90982d.H(kVar);
        }
    }

    /* JADX INFO: compiled from: POJOPropertyBuilder.java */
    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f90996a;

        static {
            int[] iArr = new int[w.a.values().length];
            f90996a = iArr;
            try {
                iArr[w.a.READ_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f90996a[w.a.READ_WRITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f90996a[w.a.WRITE_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f90996a[w.a.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: POJOPropertyBuilder.java */
    protected static final class g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f90997a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g<T> f90998b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ro.w f90999c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f91000d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f91001e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f91002f;

        public g(T t11, g<T> gVar, ro.w wVar, boolean z11, boolean z12, boolean z13) {
            this.f90997a = t11;
            this.f90998b = gVar;
            ro.w wVar2 = (wVar == null || wVar.h()) ? null : wVar;
            this.f90999c = wVar2;
            if (z11) {
                if (wVar2 == null) {
                    throw new IllegalArgumentException("Cannot pass true for 'explName' if name is null/empty");
                }
                if (!wVar.e()) {
                    z11 = false;
                }
            }
            this.f91000d = z11;
            this.f91001e = z12;
            this.f91002f = z13;
        }

        protected g<T> a(g<T> gVar) {
            g<T> gVar2 = this.f90998b;
            return gVar2 == null ? c(gVar) : c(gVar2.a(gVar));
        }

        public g<T> b() {
            g<T> gVar = this.f90998b;
            if (gVar == null) {
                return this;
            }
            g<T> gVarB = gVar.b();
            if (this.f90999c != null) {
                return gVarB.f90999c == null ? c(null) : c(gVarB);
            }
            if (gVarB.f90999c != null) {
                return gVarB;
            }
            boolean z11 = this.f91001e;
            return z11 == gVarB.f91001e ? c(gVarB) : z11 ? c(null) : gVarB;
        }

        public g<T> c(g<T> gVar) {
            return gVar == this.f90998b ? this : new g<>(this.f90997a, gVar, this.f90999c, this.f91000d, this.f91001e, this.f91002f);
        }

        public g<T> d(T t11) {
            return t11 == this.f90997a ? this : new g<>(t11, this.f90998b, this.f90999c, this.f91000d, this.f91001e, this.f91002f);
        }

        public g<T> e() {
            g<T> gVarE;
            if (!this.f91002f) {
                g<T> gVar = this.f90998b;
                return (gVar == null || (gVarE = gVar.e()) == this.f90998b) ? this : c(gVarE);
            }
            g<T> gVar2 = this.f90998b;
            if (gVar2 == null) {
                return null;
            }
            return gVar2.e();
        }

        public g<T> f() {
            return this.f90998b == null ? this : new g<>(this.f90997a, null, this.f90999c, this.f91000d, this.f91001e, this.f91002f);
        }

        public g<T> g() {
            g<T> gVar = this.f90998b;
            g<T> gVarG = gVar == null ? null : gVar.g();
            return this.f91001e ? c(gVarG) : gVarG;
        }

        public String toString() {
            String str = String.format("%s[visible=%b,ignore=%b,explicitName=%b]", this.f90997a.toString(), Boolean.valueOf(this.f91001e), Boolean.valueOf(this.f91002f), Boolean.valueOf(this.f91000d));
            if (this.f90998b == null) {
                return str;
            }
            return str + ", " + this.f90998b.toString();
        }
    }

    /* JADX INFO: compiled from: POJOPropertyBuilder.java */
    protected static class h<T extends k> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private g<T> f91003a;

        public h(g<T> gVar) {
            this.f91003a = gVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T next() {
            g<T> gVar = this.f91003a;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            T t11 = gVar.f90997a;
            this.f91003a = gVar.f90998b;
            return t11;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f91003a != null;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: POJOPropertyBuilder.java */
    private interface i<T> {
        T a(k kVar);
    }

    public h0(to.q<?> qVar, ro.b bVar, boolean z11, ro.w wVar) {
        this(qVar, bVar, z11, wVar, wVar);
    }

    private static <T> g<T> A0(g<T> gVar, g<T> gVar2) {
        return gVar == null ? gVar2 : gVar2 == null ? gVar : gVar.a(gVar2);
    }

    private <T> boolean J(g<T> gVar) {
        while (gVar != null) {
            if (gVar.f90999c != null && gVar.f91000d) {
                return true;
            }
            gVar = gVar.f90998b;
        }
        return false;
    }

    private <T> boolean K(g<T> gVar) {
        while (gVar != null) {
            if (!gVar.f91002f && gVar.f90999c != null && gVar.f91000d) {
                return true;
            }
            gVar = gVar.f90998b;
        }
        return false;
    }

    private <T> boolean L(g<T> gVar) {
        while (gVar != null) {
            ro.w wVar = gVar.f90999c;
            if (wVar != null && wVar.e()) {
                return true;
            }
            gVar = gVar.f90998b;
        }
        return false;
    }

    private <T> boolean M(g<T> gVar) {
        ro.w wVar;
        while (gVar != null) {
            if (!gVar.f91002f && (wVar = gVar.f90999c) != null && wVar.e()) {
                return true;
            }
            gVar = gVar.f90998b;
        }
        return false;
    }

    private <T> boolean N(g<T> gVar) {
        while (gVar != null) {
            if (gVar.f91002f) {
                return true;
            }
            gVar = gVar.f90998b;
        }
        return false;
    }

    private <T> boolean O(g<T> gVar) {
        while (gVar != null) {
            if (gVar.f91001e) {
                return true;
            }
            gVar = gVar.f90998b;
        }
        return false;
    }

    private <T extends k> g<T> P(g<T> gVar, r rVar) {
        k kVar = (k) gVar.f90997a.p(rVar);
        g<T> gVar2 = gVar.f90998b;
        g gVarC = gVar;
        if (gVar2 != null) {
            gVarC = gVar.c(P(gVar2, rVar));
        }
        return gVarC.d(kVar);
    }

    private void Q(Collection<ro.w> collection, Map<ro.w, h0> map, g<?> gVar) {
        for (g gVar2 = gVar; gVar2 != null; gVar2 = gVar2.f90998b) {
            ro.w wVar = gVar2.f90999c;
            if (gVar2.f91000d && wVar != null) {
                h0 h0Var = map.get(wVar);
                if (h0Var == null) {
                    h0Var = new h0(this.f90981c, this.f90982d, this.f90980b, this.f90984f, wVar);
                    map.put(wVar, h0Var);
                }
                if (gVar == this.f90985g) {
                    h0Var.f90985g = gVar2.c(h0Var.f90985g);
                } else if (gVar == this.f90987i) {
                    h0Var.f90987i = gVar2.c(h0Var.f90987i);
                } else if (gVar == this.f90988j) {
                    h0Var.f90988j = gVar2.c(h0Var.f90988j);
                } else {
                    if (gVar != this.f90986h) {
                        throw new IllegalStateException("Internal error: mismatched accessors, property: " + this);
                    }
                    h0Var.f90986h = gVar2.c(h0Var.f90986h);
                }
            } else if (gVar2.f91001e) {
                throw new IllegalStateException("Conflicting/ambiguous property name definitions (implicit name " + ip.h.W(this.f90983e) + "): found multiple explicit names: " + collection + ", but also implicit accessor: " + gVar2);
            }
        }
    }

    private Set<ro.w> R(g<? extends k> gVar, Set<ro.w> set) {
        for (g gVar2 = gVar; gVar2 != null; gVar2 = gVar2.f90998b) {
            if (gVar2.f91000d && gVar2.f90999c != null) {
                if (set == null) {
                    set = new HashSet<>();
                }
                set.add(gVar2.f90999c);
            }
        }
        return set;
    }

    private <T extends k> r S(g<T> gVar) {
        r rVarJ = gVar.f90997a.j();
        g<T> gVar2 = gVar.f90998b;
        return gVar2 != null ? r.f(rVarJ, S(gVar2)) : rVarJ;
    }

    private r V(int i11, g<? extends k>... gVarArr) {
        r rVarS = S(gVarArr[i11]);
        do {
            i11++;
            if (i11 >= gVarArr.length) {
                return rVarS;
            }
        } while (gVarArr[i11] == null);
        return r.f(rVarS, V(i11, gVarArr));
    }

    private <T> g<T> X(g<T> gVar) {
        return gVar == null ? gVar : gVar.e();
    }

    private <T> g<T> Y(g<T> gVar) {
        return gVar == null ? gVar : gVar.g();
    }

    private <T> g<T> e0(g<T> gVar) {
        return gVar == null ? gVar : gVar.b();
    }

    @Override // yo.u
    public boolean B() {
        return this.f90986h != null;
    }

    public void B0(boolean z11) {
        if (z11) {
            g<l> gVar = this.f90987i;
            if (gVar != null) {
                this.f90987i = P(this.f90987i, V(0, gVar, this.f90985g, this.f90986h, this.f90988j));
                return;
            }
            g<yo.i> gVar2 = this.f90985g;
            if (gVar2 != null) {
                this.f90985g = P(this.f90985g, V(0, gVar2, this.f90986h, this.f90988j));
                return;
            }
            return;
        }
        g<o> gVar3 = this.f90986h;
        if (gVar3 != null) {
            this.f90986h = P(this.f90986h, V(0, gVar3, this.f90988j, this.f90985g, this.f90987i));
            return;
        }
        g<l> gVar4 = this.f90988j;
        if (gVar4 != null) {
            this.f90988j = P(this.f90988j, V(0, gVar4, this.f90985g, this.f90987i));
            return;
        }
        g<yo.i> gVar5 = this.f90985g;
        if (gVar5 != null) {
            this.f90985g = P(this.f90985g, V(0, gVar5, this.f90987i));
        }
    }

    @Override // yo.u
    public boolean C() {
        return this.f90985g != null;
    }

    public void C0() {
        this.f90986h = null;
    }

    @Override // yo.u
    public boolean D(ro.w wVar) {
        return this.f90983e.equals(wVar);
    }

    public void D0() {
        this.f90985g = X(this.f90985g);
        this.f90987i = X(this.f90987i);
        this.f90988j = X(this.f90988j);
        this.f90986h = X(this.f90986h);
    }

    @Override // yo.u
    public boolean E() {
        return this.f90988j != null;
    }

    public w.a E0(boolean z11, f0 f0Var) {
        w.a aVarQ0 = q0();
        if (aVarQ0 == null) {
            aVarQ0 = w.a.AUTO;
        }
        int i11 = f.f90996a[aVarQ0.ordinal()];
        if (i11 == 1) {
            if (f0Var != null) {
                f0Var.k(getName());
                Iterator<ro.w> it = r0().iterator();
                while (it.hasNext()) {
                    f0Var.k(it.next().c());
                }
            }
            this.f90988j = null;
            this.f90986h = null;
            if (!this.f90980b) {
                this.f90985g = null;
            }
        } else if (i11 != 2) {
            if (i11 != 3) {
                this.f90987i = Y(this.f90987i);
                this.f90986h = Y(this.f90986h);
                if (!z11 || this.f90987i == null) {
                    this.f90985g = Y(this.f90985g);
                    this.f90988j = Y(this.f90988j);
                    return aVarQ0;
                }
            } else {
                this.f90987i = null;
                if (this.f90980b) {
                    this.f90985g = null;
                    return aVarQ0;
                }
            }
        }
        return aVarQ0;
    }

    @Override // yo.u
    public boolean F() {
        return L(this.f90985g) || L(this.f90987i) || L(this.f90988j) || J(this.f90986h);
    }

    public void F0() {
        this.f90985g = e0(this.f90985g);
        this.f90987i = e0(this.f90987i);
        this.f90988j = e0(this.f90988j);
        this.f90986h = e0(this.f90986h);
    }

    @Override // yo.u
    public boolean G() {
        return J(this.f90985g) || J(this.f90987i) || J(this.f90988j) || J(this.f90986h);
    }

    public h0 G0(ro.w wVar) {
        return new h0(this, wVar);
    }

    @Override // yo.u
    public boolean H() {
        Boolean bool = (Boolean) s0(new c());
        return bool != null && bool.booleanValue();
    }

    public h0 H0(String str) {
        ro.w wVarJ = this.f90983e.j(str);
        return wVarJ == this.f90983e ? this : new h0(this, wVarJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[PHI: r1 r7
      0x0035: PHI (r1v3 boolean) = (r1v0 boolean), (r1v6 boolean) binds: [B:5:0x000b, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r7v5 ro.v) = (r7v0 ro.v), (r7v9 ro.v) binds: [B:5:0x000b, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected ro.v T(ro.v r7, yo.k r8) {
        /*
            r6 = this;
            yo.k r0 = r6.o()
            r1 = 1
            r2 = 0
            if (r8 == 0) goto L72
            ro.b r3 = r6.f90982d
            r4 = 0
            if (r3 == 0) goto L35
            if (r0 == 0) goto L24
            java.lang.Boolean r3 = r3.y(r8)
            if (r3 == 0) goto L24
            boolean r1 = r3.booleanValue()
            if (r1 == 0) goto L23
            ro.v$a r1 = ro.v.a.b(r0)
            ro.v r7 = r7.i(r1)
        L23:
            r1 = r4
        L24:
            ro.b r3 = r6.f90982d
            io.b0$a r3 = r3.b0(r8)
            if (r3 == 0) goto L35
            io.j0 r2 = r3.g()
            io.j0 r3 = r3.f()
            goto L36
        L35:
            r3 = r2
        L36:
            if (r1 != 0) goto L3c
            if (r2 == 0) goto L3c
            if (r3 != 0) goto L73
        L3c:
            java.lang.Class r8 = r6.W(r8)
            to.q<?> r5 = r6.f90981c
            to.g r8 = r5.j(r8)
            io.b0$a r5 = r8.h()
            if (r5 == 0) goto L58
            if (r2 != 0) goto L52
            io.j0 r2 = r5.g()
        L52:
            if (r3 != 0) goto L58
            io.j0 r3 = r5.f()
        L58:
            if (r1 == 0) goto L73
            if (r0 == 0) goto L73
            java.lang.Boolean r8 = r8.g()
            if (r8 == 0) goto L73
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L70
            ro.v$a r8 = ro.v.a.c(r0)
            ro.v r7 = r7.i(r8)
        L70:
            r1 = r4
            goto L73
        L72:
            r3 = r2
        L73:
            if (r1 != 0) goto L79
            if (r2 == 0) goto L79
            if (r3 != 0) goto La5
        L79:
            to.q<?> r8 = r6.f90981c
            io.b0$a r8 = r8.r()
            if (r2 != 0) goto L85
            io.j0 r2 = r8.g()
        L85:
            if (r3 != 0) goto L8b
            io.j0 r3 = r8.f()
        L8b:
            if (r1 == 0) goto La5
            to.q<?> r8 = r6.f90981c
            java.lang.Boolean r8 = r8.n()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r8 = r1.equals(r8)
            if (r8 == 0) goto La5
            if (r0 == 0) goto La5
            ro.v$a r8 = ro.v.a.a(r0)
            ro.v r7 = r7.i(r8)
        La5:
            if (r2 != 0) goto Lab
            if (r3 == 0) goto Laa
            goto Lab
        Laa:
            return r7
        Lab:
            ro.v r7 = r7.j(r2, r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.h0.T(ro.v, yo.k):ro.v");
    }

    protected int U(l lVar) {
        String strD = lVar.d();
        if (!strD.startsWith("get") || strD.length() <= 3) {
            return (!strD.startsWith("is") || strD.length() <= 2) ? 3 : 2;
        }
        return 1;
    }

    protected Class<?> W(k kVar) {
        if (kVar instanceof l) {
            l lVar = (l) kVar;
            if (lVar.v() > 0) {
                return lVar.x(0).q();
            }
        }
        return kVar.f().q();
    }

    protected l Z(l lVar, l lVar2) {
        Class<?> clsK = lVar.k();
        Class<?> clsK2 = lVar2.k();
        if (clsK != clsK2) {
            if (!clsK.isAssignableFrom(clsK2)) {
                if (!clsK2.isAssignableFrom(clsK)) {
                }
            }
        }
        int iD0 = d0(lVar2);
        int iD02 = d0(lVar);
        if (iD0 != iD02) {
            return iD0 < iD02 ? lVar2 : lVar;
        }
        ro.b bVar = this.f90982d;
        if (bVar == null) {
            return null;
        }
        return bVar.y0(this.f90981c, lVar, lVar2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected l c0(g<l> gVar, g<l> gVar2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(gVar.f90997a);
        arrayList.add(gVar2.f90997a);
        g gVar3 = gVar2.f90998b;
        g gVar4 = gVar;
        while (gVar3 != null) {
            l lVarZ = Z((l) gVar4.f90997a, (l) gVar3.f90997a);
            if (lVarZ != gVar4.f90997a) {
                T t11 = gVar3.f90997a;
                if (lVarZ == t11) {
                    arrayList.clear();
                    gVar4 = gVar3;
                } else {
                    arrayList.add(t11);
                }
            }
            gVar3 = gVar3.f90998b;
            gVar4 = gVar4;
        }
        if (arrayList.isEmpty()) {
            this.f90988j = gVar4.f();
            return (l) gVar4.f90997a;
        }
        throw new IllegalArgumentException(String.format("Conflicting setter definitions for property \"%s\": %s", getName(), (String) arrayList.stream().map(new Function() { // from class: yo.g0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((l) obj).l();
            }
        }).collect(Collectors.joining(" vs "))));
    }

    @Override // yo.u
    public boolean d() {
        return (this.f90986h == null && this.f90988j == null && this.f90985g == null) ? false : true;
    }

    protected int d0(l lVar) {
        String strD = lVar.d();
        return (!strD.startsWith("set") || strD.length() <= 3) ? 2 : 1;
    }

    public void f0(h0 h0Var) {
        this.f90985g = A0(this.f90985g, h0Var.f90985g);
        this.f90986h = A0(this.f90986h, h0Var.f90986h);
        this.f90987i = A0(this.f90987i, h0Var.f90987i);
        this.f90988j = A0(this.f90988j, h0Var.f90988j);
    }

    public void g0(o oVar, ro.w wVar, boolean z11, boolean z12, boolean z13) {
        this.f90986h = new g<>(oVar, this.f90986h, wVar, z11, z12, z13);
    }

    @Override // yo.u
    public ro.w getFullName() {
        return this.f90983e;
    }

    @Override // yo.u, ip.t
    public String getName() {
        ro.w wVar = this.f90983e;
        if (wVar == null) {
            return null;
        }
        return wVar.c();
    }

    @Override // yo.u
    public boolean h() {
        return (this.f90987i == null && this.f90985g == null) ? false : true;
    }

    public void h0(yo.i iVar, ro.w wVar, boolean z11, boolean z12, boolean z13) {
        this.f90985g = new g<>(iVar, this.f90985g, wVar, z11, z12, z13);
    }

    @Override // yo.u
    public ro.v i() {
        if (this.f90989k == null) {
            k kVarX0 = x0();
            if (kVarX0 == null) {
                this.f90989k = ro.v.f66173j;
            } else {
                Boolean boolR0 = this.f90982d.r0(kVarX0);
                String strL = this.f90982d.L(kVarX0);
                Integer numQ = this.f90982d.Q(kVarX0);
                String strK = this.f90982d.K(kVarX0);
                if (boolR0 == null && numQ == null && strK == null) {
                    ro.v vVarH = ro.v.f66173j;
                    if (strL != null) {
                        vVarH = vVarH.h(strL);
                    }
                    this.f90989k = vVarH;
                } else {
                    this.f90989k = ro.v.a(boolR0, strL, numQ, strK);
                }
                if (!this.f90980b) {
                    this.f90989k = T(this.f90989k, kVarX0);
                }
            }
        }
        return this.f90989k;
    }

    public void i0(l lVar, ro.w wVar, boolean z11, boolean z12, boolean z13) {
        this.f90987i = new g<>(lVar, this.f90987i, wVar, z11, z12, z13);
    }

    @Override // yo.u
    public r.b j() {
        k kVarO = o();
        ro.b bVar = this.f90982d;
        r.b bVarO = bVar == null ? null : bVar.O(kVarO);
        return bVarO == null ? r.b.c() : bVarO;
    }

    public void j0(l lVar, ro.w wVar, boolean z11, boolean z12, boolean z13) {
        this.f90988j = new g<>(lVar, this.f90988j, wVar, z11, z12, z13);
    }

    @Override // yo.u
    public e0 k() {
        return (e0) s0(new d());
    }

    public boolean k0() {
        return M(this.f90985g) || M(this.f90987i) || M(this.f90988j) || K(this.f90986h);
    }

    public boolean l0() {
        return N(this.f90985g) || N(this.f90987i) || N(this.f90988j) || N(this.f90986h);
    }

    @Override // yo.u
    public b.a m() {
        b.a aVar = this.f90990l;
        if (aVar != null) {
            if (aVar == f90979m) {
                return null;
            }
            return aVar;
        }
        b.a aVar2 = (b.a) s0(new b());
        this.f90990l = aVar2 == null ? f90979m : aVar2;
        return aVar2;
    }

    public boolean m0() {
        return O(this.f90985g) || O(this.f90987i) || O(this.f90988j) || O(this.f90986h);
    }

    @Override // yo.u
    public Class<?>[] n() {
        return (Class[]) s0(new a());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public int compareTo(h0 h0Var) {
        if (this.f90986h != null) {
            if (h0Var.f90986h == null) {
                return -1;
            }
        } else if (h0Var.f90986h != null) {
            return 1;
        }
        return getName().compareTo(h0Var.getName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yo.u
    public o p() {
        g gVar = this.f90986h;
        if (gVar == null) {
            return null;
        }
        while (!(((o) gVar.f90997a).r() instanceof yo.f)) {
            gVar = gVar.f90998b;
            if (gVar == null) {
                return this.f90986h.f90997a;
            }
        }
        return (o) gVar.f90997a;
    }

    public Collection<h0> p0(Collection<ro.w> collection) {
        HashMap map = new HashMap();
        Q(collection, map, this.f90985g);
        Q(collection, map, this.f90987i);
        Q(collection, map, this.f90988j);
        Q(collection, map, this.f90986h);
        return map.values();
    }

    @Override // yo.u
    public Iterator<o> q() {
        g<o> gVar = this.f90986h;
        return gVar == null ? ip.h.n() : new h(gVar);
    }

    public w.a q0() {
        return (w.a) t0(new e(), w.a.AUTO);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yo.u
    public yo.i r() {
        g<yo.i> gVar = this.f90985g;
        if (gVar == null) {
            return null;
        }
        yo.i iVar = gVar.f90997a;
        for (g gVar2 = gVar.f90998b; gVar2 != null; gVar2 = gVar2.f90998b) {
            yo.i iVar2 = (yo.i) gVar2.f90997a;
            Class<?> clsK = iVar.k();
            Class<?> clsK2 = iVar2.k();
            if (clsK != clsK2) {
                if (clsK.isAssignableFrom(clsK2)) {
                    iVar = iVar2;
                } else if (clsK2.isAssignableFrom(clsK)) {
                }
            }
            throw new IllegalArgumentException("Multiple fields representing property \"" + getName() + "\": " + iVar.l() + " vs " + iVar2.l());
        }
        return iVar;
    }

    public Set<ro.w> r0() {
        Set<ro.w> setR = R(this.f90986h, R(this.f90988j, R(this.f90987i, R(this.f90985g, null))));
        return setR == null ? Collections.EMPTY_SET : setR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // yo.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public yo.l s() {
        /*
            r5 = this;
            yo.h0$g<yo.l> r0 = r5.f90987i
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            yo.h0$g<T> r1 = r0.f90998b
            if (r1 != 0) goto Lf
            T r0 = r0.f90997a
            yo.l r0 = (yo.l) r0
            return r0
        Lf:
            if (r1 == 0) goto L84
            T r2 = r0.f90997a
            yo.l r2 = (yo.l) r2
            java.lang.Class r2 = r2.k()
            T r3 = r1.f90997a
            yo.l r3 = (yo.l) r3
            java.lang.Class r3 = r3.k()
            if (r2 == r3) goto L31
            boolean r4 = r2.isAssignableFrom(r3)
            if (r4 == 0) goto L2a
            goto L45
        L2a:
            boolean r2 = r3.isAssignableFrom(r2)
            if (r2 == 0) goto L31
            goto L46
        L31:
            T r2 = r1.f90997a
            yo.l r2 = (yo.l) r2
            int r2 = r5.U(r2)
            T r3 = r0.f90997a
            yo.l r3 = (yo.l) r3
            int r3 = r5.U(r3)
            if (r2 == r3) goto L49
            if (r2 >= r3) goto L46
        L45:
            r0 = r1
        L46:
            yo.h0$g<T> r1 = r1.f90998b
            goto Lf
        L49:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Conflicting getter definitions for property \""
            r3.append(r4)
            java.lang.String r4 = r5.getName()
            r3.append(r4)
            java.lang.String r4 = "\": "
            r3.append(r4)
            T r0 = r0.f90997a
            yo.l r0 = (yo.l) r0
            java.lang.String r0 = r0.l()
            r3.append(r0)
            java.lang.String r0 = " vs "
            r3.append(r0)
            T r0 = r1.f90997a
            yo.l r0 = (yo.l) r0
            java.lang.String r0 = r0.l()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L84:
            yo.h0$g r1 = r0.f()
            r5.f90987i = r1
            T r0 = r0.f90997a
            yo.l r0 = (yo.l) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.h0.s():yo.l");
    }

    protected <T> T s0(i<T> iVar) {
        g<l> gVar;
        g<yo.i> gVar2;
        if (this.f90982d != null) {
            if (this.f90980b) {
                g<l> gVar3 = this.f90987i;
                if (gVar3 != null) {
                    tA = iVar.a(gVar3.f90997a);
                }
            } else {
                g<o> gVar4 = this.f90986h;
                tA = gVar4 != null ? iVar.a(gVar4.f90997a) : null;
                if (tA == null && (gVar = this.f90988j) != null) {
                    tA = iVar.a(gVar.f90997a);
                }
            }
            if (tA == null && (gVar2 = this.f90985g) != null) {
                return iVar.a(gVar2.f90997a);
            }
        }
        return tA;
    }

    protected <T> T t0(i<T> iVar, T t11) {
        T tA;
        T tA2;
        T tA3;
        T tA4;
        T tA5;
        T tA6;
        T tA7;
        T tA8;
        if (this.f90982d == null) {
            return null;
        }
        if (this.f90980b) {
            g<l> gVar = this.f90987i;
            if (gVar != null && (tA8 = iVar.a(gVar.f90997a)) != null && tA8 != t11) {
                return tA8;
            }
            g<yo.i> gVar2 = this.f90985g;
            if (gVar2 != null && (tA7 = iVar.a(gVar2.f90997a)) != null && tA7 != t11) {
                return tA7;
            }
            g<o> gVar3 = this.f90986h;
            if (gVar3 != null && (tA6 = iVar.a(gVar3.f90997a)) != null && tA6 != t11) {
                return tA6;
            }
            g<l> gVar4 = this.f90988j;
            if (gVar4 == null || (tA5 = iVar.a(gVar4.f90997a)) == null || tA5 == t11) {
                return null;
            }
            return tA5;
        }
        g<o> gVar5 = this.f90986h;
        if (gVar5 != null && (tA4 = iVar.a(gVar5.f90997a)) != null && tA4 != t11) {
            return tA4;
        }
        g<l> gVar6 = this.f90988j;
        if (gVar6 != null && (tA3 = iVar.a(gVar6.f90997a)) != null && tA3 != t11) {
            return tA3;
        }
        g<yo.i> gVar7 = this.f90985g;
        if (gVar7 != null && (tA2 = iVar.a(gVar7.f90997a)) != null && tA2 != t11) {
            return tA2;
        }
        g<l> gVar8 = this.f90987i;
        if (gVar8 == null || (tA = iVar.a(gVar8.f90997a)) == null || tA == t11) {
            return null;
        }
        return tA;
    }

    public String toString() {
        return "[Property '" + this.f90983e + "'; ctors: " + this.f90986h + ", field(s): " + this.f90985g + ", getter(s): " + this.f90987i + ", setter(s): " + this.f90988j + "]";
    }

    protected yo.i u0() {
        g<yo.i> gVar = this.f90985g;
        if (gVar == null) {
            return null;
        }
        return gVar.f90997a;
    }

    @Override // yo.u
    public k v() {
        if (this.f90980b) {
            return o();
        }
        k kVarT = t();
        return kVarT == null ? o() : kVarT;
    }

    protected l v0() {
        g<l> gVar = this.f90987i;
        if (gVar == null) {
            return null;
        }
        return gVar.f90997a;
    }

    @Override // yo.u
    public ro.k w() {
        if (this.f90980b) {
            yo.b bVarS = s();
            return (bVarS == null && (bVarS = r()) == null) ? hp.p.P() : bVarS.f();
        }
        yo.b bVarP = p();
        if (bVarP == null) {
            l lVarY = y();
            if (lVarY != null) {
                return lVarY.x(0);
            }
            bVarP = r();
        }
        return (bVarP == null && (bVarP = s()) == null) ? hp.p.P() : bVarP.f();
    }

    public String w0() {
        return this.f90984f.c();
    }

    @Override // yo.u
    public Class<?> x() {
        return w().q();
    }

    protected k x0() {
        if (this.f90980b) {
            g<l> gVar = this.f90987i;
            if (gVar != null) {
                return gVar.f90997a;
            }
            g<yo.i> gVar2 = this.f90985g;
            if (gVar2 != null) {
                return gVar2.f90997a;
            }
            return null;
        }
        g<o> gVar3 = this.f90986h;
        if (gVar3 != null) {
            return gVar3.f90997a;
        }
        g<l> gVar4 = this.f90988j;
        if (gVar4 != null) {
            return gVar4.f90997a;
        }
        g<yo.i> gVar5 = this.f90985g;
        if (gVar5 != null) {
            return gVar5.f90997a;
        }
        g<l> gVar6 = this.f90987i;
        if (gVar6 != null) {
            return gVar6.f90997a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yo.u
    public l y() {
        g gVar = this.f90988j;
        if (gVar == null) {
            return null;
        }
        g gVar2 = gVar.f90998b;
        if (gVar2 == null) {
            return (l) gVar.f90997a;
        }
        while (gVar2 != null) {
            l lVarZ = Z((l) gVar.f90997a, (l) gVar2.f90997a);
            if (lVarZ != gVar.f90997a) {
                if (lVarZ != gVar2.f90997a) {
                    return c0(gVar, gVar2);
                }
                gVar = gVar2;
            }
            gVar2 = gVar2.f90998b;
        }
        this.f90988j = gVar.f();
        return (l) gVar.f90997a;
    }

    protected l y0() {
        g<l> gVar = this.f90988j;
        if (gVar == null) {
            return null;
        }
        return gVar.f90997a;
    }

    @Override // yo.u
    public ro.w z() {
        ro.b bVar;
        k kVarV = v();
        if (kVarV == null || (bVar = this.f90982d) == null) {
            return null;
        }
        return bVar.i0(kVarV);
    }

    public boolean z0() {
        return this.f90987i != null;
    }

    protected h0(to.q<?> qVar, ro.b bVar, boolean z11, ro.w wVar, ro.w wVar2) {
        this.f90981c = qVar;
        this.f90982d = bVar;
        this.f90984f = wVar;
        this.f90983e = wVar2;
        this.f90980b = z11;
    }

    protected h0(h0 h0Var, ro.w wVar) {
        this.f90981c = h0Var.f90981c;
        this.f90982d = h0Var.f90982d;
        this.f90984f = h0Var.f90984f;
        this.f90983e = wVar;
        this.f90985g = h0Var.f90985g;
        this.f90986h = h0Var.f90986h;
        this.f90987i = h0Var.f90987i;
        this.f90988j = h0Var.f90988j;
        this.f90980b = h0Var.f90980b;
    }
}
