package w50;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import k60.n0;
import k60.t0;
import k60.w1;
import k60.x1;
import l30.j0;
import l60.e;
import l60.f;
import l60.g;
import p40.b;
import p40.b1;
import p40.d0;
import p40.e0;
import p40.l1;
import p40.s1;
import p40.x0;
import p40.y0;
import p40.z;
import s40.k0;
import w50.j;

/* JADX INFO: compiled from: OverridingUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<j> f83017e = kotlin.collections.u.k1(ServiceLoader.load(j.class, j.class.getClassLoader()));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f83018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final e.a f83019g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l60.g f83020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l60.f f83021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e.a f83022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z30.p<t0, t0, Boolean> f83023d;

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class a implements e.a {
        a() {
        }

        private static /* synthetic */ void b(int i11) {
            Object[] objArr = new Object[3];
            if (i11 != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // l60.e.a
        public boolean a(x1 x1Var, x1 x1Var2) {
            if (x1Var == null) {
                b(0);
            }
            if (x1Var2 == null) {
                b(1);
            }
            return x1Var.equals(x1Var2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* JADX INFO: compiled from: OverridingUtil.java */
    static class b<D> implements z30.p<D, D, l30.s<p40.a, p40.a>> {
        b() {
        }

        /* JADX WARN: Incorrect types in method signature: (TD;TD;)Ll30/s<Lp40/a;Lp40/a;>; */
        @Override // z30.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public l30.s invoke(p40.a aVar, p40.a aVar2) {
            return new l30.s(aVar, aVar2);
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class c implements z30.l<p40.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p40.m f83024a;

        c(p40.m mVar) {
            this.f83024a = mVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(p40.b bVar) {
            return Boolean.valueOf(bVar.b() == this.f83024a);
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class e implements z30.l<p40.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p40.e f83025a;

        e(p40.e eVar) {
            this.f83025a = eVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean invoke(p40.b bVar) {
            boolean z11 = false;
            if (!p40.t.g(bVar.getVisibility()) && p40.t.h(bVar, this.f83025a, false)) {
                z11 = true;
            }
            return Boolean.valueOf(z11);
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class g implements z30.l<p40.b, j0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ n f83026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p40.b f83027b;

        g(n nVar, p40.b bVar) {
            this.f83026a = nVar;
            this.f83027b = bVar;
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j0 invoke(p40.b bVar) {
            this.f83026a.b(this.f83027b, bVar);
            return j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f83028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f83029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f83030c;

        static {
            int[] iArr = new int[e0.values().length];
            f83030c = iArr;
            try {
                iArr[e0.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f83030c[e0.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f83030c[e0.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f83030c[e0.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[i.a.values().length];
            f83029b = iArr2;
            try {
                iArr2[i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f83029b[i.a.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f83029b[i.a.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[j.b.values().length];
            f83028a = iArr3;
            try {
                iArr3[j.b.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f83028a[j.b.INCOMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f83028a[j.b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    public static class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final i f83031c = new i(a.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f83032a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f83033b;

        /* JADX INFO: compiled from: OverridingUtil.java */
        public enum a {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public i(a aVar, String str) {
            if (aVar == null) {
                a(3);
            }
            if (str == null) {
                a(4);
            }
            this.f83032a = aVar;
            this.f83033b = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0031  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private static /* synthetic */ void a(int r10) {
            /*
                r0 = 4
                r1 = 3
                r2 = 2
                r3 = 1
                if (r10 == r3) goto Lf
                if (r10 == r2) goto Lf
                if (r10 == r1) goto Lf
                if (r10 == r0) goto Lf
                java.lang.String r4 = "@NotNull method %s.%s must not return null"
                goto L11
            Lf:
                java.lang.String r4 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            L11:
                if (r10 == r3) goto L1b
                if (r10 == r2) goto L1b
                if (r10 == r1) goto L1b
                if (r10 == r0) goto L1b
                r5 = r2
                goto L1c
            L1b:
                r5 = r1
            L1c:
                java.lang.Object[] r5 = new java.lang.Object[r5]
                java.lang.String r6 = "success"
                java.lang.String r7 = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo"
                r8 = 0
                if (r10 == r3) goto L31
                if (r10 == r2) goto L31
                if (r10 == r1) goto L2e
                if (r10 == r0) goto L31
                r5[r8] = r7
                goto L35
            L2e:
                r5[r8] = r6
                goto L35
            L31:
                java.lang.String r9 = "debugMessage"
                r5[r8] = r9
            L35:
                switch(r10) {
                    case 1: goto L45;
                    case 2: goto L45;
                    case 3: goto L45;
                    case 4: goto L45;
                    case 5: goto L40;
                    case 6: goto L3b;
                    default: goto L38;
                }
            L38:
                r5[r3] = r6
                goto L47
            L3b:
                java.lang.String r6 = "getDebugMessage"
                r5[r3] = r6
                goto L47
            L40:
                java.lang.String r6 = "getResult"
                r5[r3] = r6
                goto L47
            L45:
                r5[r3] = r7
            L47:
                if (r10 == r3) goto L5a
                if (r10 == r2) goto L55
                if (r10 == r1) goto L50
                if (r10 == r0) goto L50
                goto L5e
            L50:
                java.lang.String r6 = "<init>"
                r5[r2] = r6
                goto L5e
            L55:
                java.lang.String r6 = "conflict"
                r5[r2] = r6
                goto L5e
            L5a:
                java.lang.String r6 = "incompatible"
                r5[r2] = r6
            L5e:
                java.lang.String r4 = java.lang.String.format(r4, r5)
                if (r10 == r3) goto L70
                if (r10 == r2) goto L70
                if (r10 == r1) goto L70
                if (r10 == r0) goto L70
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                r10.<init>(r4)
                goto L75
            L70:
                java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
                r10.<init>(r4)
            L75:
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: w50.o.i.a(int):void");
        }

        public static i b(String str) {
            if (str == null) {
                a(2);
            }
            return new i(a.CONFLICT, str);
        }

        public static i d(String str) {
            if (str == null) {
                a(1);
            }
            return new i(a.INCOMPATIBLE, str);
        }

        public static i e() {
            i iVar = f83031c;
            if (iVar == null) {
                a(0);
            }
            return iVar;
        }

        public a c() {
            a aVar = this.f83032a;
            if (aVar == null) {
                a(5);
            }
            return aVar;
        }

        public String toString() {
            return this.f83032a + ": " + this.f83033b;
        }
    }

    static {
        a aVar = new a();
        f83019g = aVar;
        f83018f = new o(aVar, g.a.f46346a, f.a.f46345a, null);
    }

    private o(e.a aVar, l60.g gVar, l60.f fVar, z30.p<t0, t0, Boolean> pVar) {
        if (aVar == null) {
            a(5);
        }
        if (gVar == null) {
            a(6);
        }
        if (fVar == null) {
            a(7);
        }
        this.f83022c = aVar;
        this.f83020a = gVar;
        this.f83021b = fVar;
        this.f83023d = pVar;
    }

    private static boolean A(x0 x0Var, x0 x0Var2) {
        if (x0Var == null || x0Var2 == null) {
            return true;
        }
        return H(x0Var, x0Var2);
    }

    public static boolean B(p40.a aVar, p40.a aVar2) {
        if (aVar == null) {
            a(65);
        }
        if (aVar2 == null) {
            a(66);
        }
        t0 returnType = aVar.getReturnType();
        t0 returnType2 = aVar2.getReturnType();
        if (!H(aVar, aVar2)) {
            return false;
        }
        w1 w1VarL = f83018f.l(aVar.getTypeParameters(), aVar2.getTypeParameters());
        if (aVar instanceof z) {
            return G(aVar, returnType, aVar2, returnType2, w1VarL);
        }
        if (!(aVar instanceof y0)) {
            throw new IllegalArgumentException("Unexpected callable: " + aVar.getClass());
        }
        y0 y0Var = (y0) aVar;
        y0 y0Var2 = (y0) aVar2;
        if (A(y0Var.getSetter(), y0Var2.getSetter())) {
            return (y0Var.K() && y0Var2.K()) ? k60.h.f43192a.m(w1VarL, returnType.P0(), returnType2.P0()) : (y0Var.K() || !y0Var2.K()) && G(aVar, returnType, aVar2, returnType2, w1VarL);
        }
        return false;
    }

    private static boolean C(p40.a aVar, Collection<p40.a> collection) {
        if (aVar == null) {
            a(69);
        }
        if (collection == null) {
            a(70);
        }
        Iterator<p40.a> it = collection.iterator();
        while (it.hasNext()) {
            if (!B(aVar, it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean G(p40.a aVar, t0 t0Var, p40.a aVar2, t0 t0Var2, w1 w1Var) {
        if (aVar == null) {
            a(71);
        }
        if (t0Var == null) {
            a(72);
        }
        if (aVar2 == null) {
            a(73);
        }
        if (t0Var2 == null) {
            a(74);
        }
        if (w1Var == null) {
            a(75);
        }
        return k60.h.f43192a.u(w1Var, t0Var.P0(), t0Var2.P0());
    }

    private static boolean H(p40.q qVar, p40.q qVar2) {
        if (qVar == null) {
            a(67);
        }
        if (qVar2 == null) {
            a(68);
        }
        Integer numD = p40.t.d(qVar.getVisibility(), qVar2.getVisibility());
        return numD == null || numD.intValue() >= 0;
    }

    public static boolean I(d0 d0Var, d0 d0Var2, boolean z11) {
        if (d0Var == null) {
            a(55);
        }
        if (d0Var2 == null) {
            a(56);
        }
        return !p40.t.g(d0Var2.getVisibility()) && p40.t.h(d0Var2, d0Var, z11);
    }

    public static <D extends p40.a> boolean J(D d11, D d12, boolean z11, boolean z12) {
        if (d11 == null) {
            a(13);
        }
        if (d12 == null) {
            a(14);
        }
        if (!d11.equals(d12) && w50.g.f83011a.k(d11.J0(), d12.J0(), z11, z12)) {
            return true;
        }
        p40.a aVarA = d12.J0();
        Iterator it = w50.i.d(d11).iterator();
        while (it.hasNext()) {
            if (w50.g.f83011a.k(aVarA, (p40.a) it.next(), z11, z12)) {
                return true;
            }
        }
        return false;
    }

    public static void K(p40.b bVar, z30.l<p40.b, j0> lVar) {
        p40.u uVar;
        if (bVar == null) {
            a(105);
        }
        for (p40.b bVar2 : bVar.d()) {
            if (bVar2.getVisibility() == p40.t.f60945g) {
                K(bVar2, lVar);
            }
        }
        if (bVar.getVisibility() != p40.t.f60945g) {
            return;
        }
        p40.u uVarH = h(bVar);
        if (uVarH == null) {
            if (lVar != null) {
                lVar.invoke(bVar);
            }
            uVar = p40.t.f60943e;
        } else {
            uVar = uVarH;
        }
        if (bVar instanceof k0) {
            ((k0) bVar).b1(uVar);
            Iterator<x0> it = ((y0) bVar).u().iterator();
            while (it.hasNext()) {
                K(it.next(), uVarH == null ? null : lVar);
            }
            return;
        }
        if (bVar instanceof s40.s) {
            ((s40.s) bVar).i1(uVar);
            return;
        }
        s40.j0 j0Var = (s40.j0) bVar;
        j0Var.N0(uVar);
        if (uVar != j0Var.T().getVisibility()) {
            j0Var.L0(false);
        }
    }

    public static <H> H L(Collection<H> collection, z30.l<H, p40.a> lVar) {
        H h11;
        if (collection == null) {
            a(76);
        }
        if (lVar == null) {
            a(77);
        }
        if (collection.size() == 1) {
            H h12 = (H) kotlin.collections.u.r0(collection);
            if (h12 == null) {
                a(78);
            }
            return h12;
        }
        ArrayList arrayList = new ArrayList(2);
        List listH0 = kotlin.collections.u.H0(collection, lVar);
        H h13 = (H) kotlin.collections.u.r0(collection);
        p40.a aVarInvoke = lVar.invoke(h13);
        for (H h14 : collection) {
            p40.a aVarInvoke2 = lVar.invoke(h14);
            if (C(aVarInvoke2, listH0)) {
                arrayList.add(h14);
            }
            if (B(aVarInvoke2, aVarInvoke) && !B(aVarInvoke, aVarInvoke2)) {
                h13 = h14;
            }
        }
        if (arrayList.isEmpty()) {
            if (h13 == null) {
                a(79);
            }
            return h13;
        }
        if (arrayList.size() == 1) {
            H h15 = (H) kotlin.collections.u.r0(arrayList);
            if (h15 == null) {
                a(80);
            }
            return h15;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                h11 = null;
                break;
            }
            h11 = (H) it.next();
            if (!n0.b(lVar.invoke(h11).getReturnType())) {
                break;
            }
        }
        if (h11 != null) {
            return h11;
        }
        H h16 = (H) kotlin.collections.u.r0(arrayList);
        if (h16 == null) {
            a(82);
        }
        return h16;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void a(int r24) {
        /*
            Method dump skipped, instruction units count: 1298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w50.o.a(int):void");
    }

    private static boolean b(Collection<p40.b> collection) {
        if (collection == null) {
            a(61);
        }
        if (collection.size() < 2) {
            return true;
        }
        return kotlin.collections.u.d0(collection, new c(collection.iterator().next().b()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        r1.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean c(p40.l1 r4, p40.l1 r5, k60.w1 r6) {
        /*
            if (r4 != 0) goto L7
            r0 = 47
            a(r0)
        L7:
            if (r5 != 0) goto Le
            r0 = 48
            a(r0)
        Le:
            if (r6 != 0) goto L15
            r0 = 49
            a(r0)
        L15:
            java.util.List r4 = r4.getUpperBounds()
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List r5 = r5.getUpperBounds()
            r0.<init>(r5)
            int r5 = r4.size()
            int r1 = r0.size()
            r2 = 0
            if (r5 == r1) goto L2e
            return r2
        L2e:
            java.util.Iterator r4 = r4.iterator()
        L32:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L59
            java.lang.Object r5 = r4.next()
            k60.t0 r5 = (k60.t0) r5
            java.util.ListIterator r1 = r0.listIterator()
        L42:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L58
            java.lang.Object r3 = r1.next()
            k60.t0 r3 = (k60.t0) r3
            boolean r3 = d(r5, r3, r6)
            if (r3 == 0) goto L42
            r1.remove()
            goto L32
        L58:
            return r2
        L59:
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: w50.o.c(p40.l1, p40.l1, k60.w1):boolean");
    }

    private static boolean d(t0 t0Var, t0 t0Var2, w1 w1Var) {
        if (t0Var == null) {
            a(44);
        }
        if (t0Var2 == null) {
            a(45);
        }
        if (w1Var == null) {
            a(46);
        }
        if (k60.x0.a(t0Var) && k60.x0.a(t0Var2)) {
            return true;
        }
        return k60.h.f43192a.m(w1Var, t0Var.P0(), t0Var2.P0());
    }

    private static i e(p40.a aVar, p40.a aVar2) {
        if ((aVar.M() == null) != (aVar2.M() == null)) {
            return i.d("Receiver presence mismatch");
        }
        if (aVar.i().size() != aVar2.i().size()) {
            return i.d("Value parameter number mismatch");
        }
        return null;
    }

    private static void f(p40.b bVar, Set<p40.b> set) {
        if (bVar == null) {
            a(17);
        }
        if (set == null) {
            a(18);
        }
        if (bVar.getKind().a()) {
            set.add(bVar);
            return;
        }
        if (bVar.d().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + bVar);
        }
        Iterator<? extends p40.b> it = bVar.d().iterator();
        while (it.hasNext()) {
            f(it.next(), set);
        }
    }

    private static List<t0> g(p40.a aVar) {
        b1 b1VarM = aVar.M();
        ArrayList arrayList = new ArrayList();
        if (b1VarM != null) {
            arrayList.add(b1VarM.getType());
        }
        Iterator<s1> it = aVar.i().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getType());
        }
        return arrayList;
    }

    private static p40.u h(p40.b bVar) {
        if (bVar == null) {
            a(106);
        }
        Collection<? extends p40.b> collectionD = bVar.d();
        p40.u uVarU = u(collectionD);
        if (uVarU == null) {
            return null;
        }
        if (bVar.getKind() != b.a.FAKE_OVERRIDE) {
            return uVarU.f();
        }
        for (p40.b bVar2 : collectionD) {
            if (bVar2.q() != e0.ABSTRACT && !bVar2.getVisibility().equals(uVarU)) {
                return null;
            }
        }
        return uVarU;
    }

    public static o i(l60.g gVar, e.a aVar) {
        if (gVar == null) {
            a(3);
        }
        if (aVar == null) {
            a(4);
        }
        return new o(aVar, gVar, f.a.f46345a, null);
    }

    private static void j(Collection<p40.b> collection, p40.e eVar, n nVar) {
        if (collection == null) {
            a(83);
        }
        if (eVar == null) {
            a(84);
        }
        if (nVar == null) {
            a(85);
        }
        Collection<p40.b> collectionT = t(eVar, collection);
        boolean zIsEmpty = collectionT.isEmpty();
        if (!zIsEmpty) {
            collection = collectionT;
        }
        p40.b bVarQ = ((p40.b) L(collection, new d())).Q(eVar, n(collection, eVar), zIsEmpty ? p40.t.f60946h : p40.t.f60945g, b.a.FAKE_OVERRIDE, false);
        nVar.d(bVarQ, collection);
        nVar.a(bVarQ);
    }

    private static void k(p40.e eVar, Collection<p40.b> collection, n nVar) {
        if (eVar == null) {
            a(62);
        }
        if (collection == null) {
            a(63);
        }
        if (nVar == null) {
            a(64);
        }
        if (b(collection)) {
            Iterator<p40.b> it = collection.iterator();
            while (it.hasNext()) {
                j(Collections.singleton(it.next()), eVar, nVar);
            }
        } else {
            LinkedList linkedList = new LinkedList(collection);
            while (!linkedList.isEmpty()) {
                j(q(x.a(linkedList), linkedList, nVar), eVar, nVar);
            }
        }
    }

    private w1 l(List<l1> list, List<l1> list2) {
        if (list == null) {
            a(40);
        }
        if (list2 == null) {
            a(41);
        }
        if (list.isEmpty()) {
            w1 w1VarM0 = new p(null, this.f83022c, this.f83020a, this.f83021b, this.f83023d).M0(true, true, false);
            if (w1VarM0 == null) {
                a(42);
            }
            return w1VarM0;
        }
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < list.size(); i11++) {
            map.put(list.get(i11).j(), list2.get(i11).j());
        }
        w1 w1VarM02 = new p(map, this.f83022c, this.f83020a, this.f83021b, this.f83023d).M0(true, true, false);
        if (w1VarM02 == null) {
            a(43);
        }
        return w1VarM02;
    }

    public static o m(l60.g gVar) {
        if (gVar == null) {
            a(0);
        }
        return new o(f83019g, gVar, f.a.f46345a, null);
    }

    private static e0 n(Collection<p40.b> collection, p40.e eVar) {
        if (collection == null) {
            a(86);
        }
        if (eVar == null) {
            a(87);
        }
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (p40.b bVar : collection) {
            int i11 = h.f83030c[bVar.q().ordinal()];
            if (i11 == 1) {
                e0 e0Var = e0.FINAL;
                if (e0Var == null) {
                    a(88);
                }
                return e0Var;
            }
            if (i11 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + bVar);
            }
            if (i11 == 3) {
                z12 = true;
            } else if (i11 == 4) {
                z13 = true;
            }
        }
        if (eVar.g0() && eVar.q() != e0.ABSTRACT && eVar.q() != e0.SEALED) {
            z11 = true;
        }
        if (z12 && !z13) {
            e0 e0Var2 = e0.OPEN;
            if (e0Var2 == null) {
                a(89);
            }
            return e0Var2;
        }
        if (!z12 && z13) {
            e0 e0VarQ = z11 ? eVar.q() : e0.ABSTRACT;
            if (e0VarQ == null) {
                a(90);
            }
            return e0VarQ;
        }
        HashSet hashSet = new HashSet();
        Iterator<p40.b> it = collection.iterator();
        while (it.hasNext()) {
            hashSet.addAll(z(it.next()));
        }
        return y(r(hashSet), z11, eVar.q());
    }

    private Collection<p40.b> o(p40.b bVar, Collection<? extends p40.b> collection, p40.e eVar, n nVar) {
        if (bVar == null) {
            a(57);
        }
        if (collection == null) {
            a(58);
        }
        if (eVar == null) {
            a(59);
        }
        if (nVar == null) {
            a(60);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        u60.k kVarC = u60.k.c();
        for (p40.b bVar2 : collection) {
            i.a aVarC = D(bVar2, bVar, eVar).c();
            boolean zI = I(bVar, bVar2, false);
            int i11 = h.f83029b[aVarC.ordinal()];
            if (i11 == 1) {
                if (zI) {
                    kVarC.add(bVar2);
                }
                arrayList.add(bVar2);
            } else if (i11 == 2) {
                if (zI) {
                    nVar.c(bVar2, bVar);
                }
                arrayList.add(bVar2);
            }
        }
        nVar.d(bVar, kVarC);
        return arrayList;
    }

    public static <H> Collection<H> p(H h11, Collection<H> collection, z30.l<H, p40.a> lVar, z30.l<H, j0> lVar2) {
        if (h11 == null) {
            a(97);
        }
        if (collection == null) {
            a(98);
        }
        if (lVar == null) {
            a(99);
        }
        if (lVar2 == null) {
            a(100);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(h11);
        p40.a aVarInvoke = lVar.invoke(h11);
        Iterator<H> it = collection.iterator();
        while (it.hasNext()) {
            H next = it.next();
            p40.a aVarInvoke2 = lVar.invoke(next);
            if (h11 == next) {
                it.remove();
            } else {
                i.a aVarX = x(aVarInvoke, aVarInvoke2);
                if (aVarX == i.a.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (aVarX == i.a.CONFLICT) {
                    lVar2.invoke(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    private static Collection<p40.b> q(p40.b bVar, Queue<p40.b> queue, n nVar) {
        if (bVar == null) {
            a(102);
        }
        if (queue == null) {
            a(103);
        }
        if (nVar == null) {
            a(104);
        }
        return p(bVar, queue, new f(), new g(nVar, bVar));
    }

    public static <D extends p40.a> Set<D> r(Set<D> set) {
        if (set == null) {
            a(8);
        }
        return s(set, !set.isEmpty() && a60.e.y(a60.e.s(set.iterator().next())), null, new b());
    }

    public static <D> Set<D> s(Set<D> set, boolean z11, z30.a<?> aVar, z30.p<? super D, ? super D, l30.s<p40.a, p40.a>> pVar) {
        if (set == null) {
            a(9);
        }
        if (pVar == null) {
            a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (aVar != null) {
                aVar.invoke();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(obj);
                    break;
                }
                l30.s<p40.a, p40.a> sVarInvoke = pVar.invoke(obj, (Object) it.next());
                p40.a aVarA = sVarInvoke.a();
                p40.a aVarB = sVarInvoke.b();
                if (!J(aVarA, aVarB, z11, true)) {
                    if (J(aVarB, aVarA, z11, true)) {
                        break;
                    }
                } else {
                    it.remove();
                }
            }
        }
        return linkedHashSet;
    }

    public static Collection<p40.b> t(p40.e eVar, Collection<p40.b> collection) {
        if (eVar == null) {
            a(94);
        }
        if (collection == null) {
            a(95);
        }
        List listO0 = kotlin.collections.u.o0(collection, new e(eVar));
        if (listO0 == null) {
            a(96);
        }
        return listO0;
    }

    public static p40.u u(Collection<? extends p40.b> collection) {
        p40.u uVar;
        if (collection == null) {
            a(107);
        }
        if (collection.isEmpty()) {
            return p40.t.f60950l;
        }
        Iterator<? extends p40.b> it = collection.iterator();
        loop0: while (true) {
            uVar = null;
            while (it.hasNext()) {
                p40.u visibility = it.next().getVisibility();
                if (uVar != null) {
                    Integer numD = p40.t.d(visibility, uVar);
                    if (numD == null) {
                        break;
                    }
                    if (numD.intValue() > 0) {
                    }
                }
                uVar = visibility;
            }
        }
        if (uVar == null) {
            return null;
        }
        Iterator<? extends p40.b> it2 = collection.iterator();
        while (it2.hasNext()) {
            Integer numD2 = p40.t.d(uVar, it2.next().getVisibility());
            if (numD2 == null || numD2.intValue() < 0) {
                return null;
            }
        }
        return uVar;
    }

    public static i w(p40.a aVar, p40.a aVar2) {
        boolean z11;
        if (aVar == null) {
            a(38);
        }
        if (aVar2 == null) {
            a(39);
        }
        boolean z12 = aVar instanceof z;
        if ((z12 && !(aVar2 instanceof z)) || (((z11 = aVar instanceof y0)) && !(aVar2 instanceof y0))) {
            return i.d("Member kind mismatch");
        }
        if (!z12 && !z11) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + aVar);
        }
        if (!aVar.getName().equals(aVar2.getName())) {
            return i.d("Name mismatch");
        }
        i iVarE = e(aVar, aVar2);
        if (iVarE != null) {
            return iVarE;
        }
        return null;
    }

    public static i.a x(p40.a aVar, p40.a aVar2) {
        o oVar = f83018f;
        i.a aVarC = oVar.D(aVar2, aVar, null).c();
        i.a aVarC2 = oVar.D(aVar, aVar2, null).c();
        i.a aVar3 = i.a.OVERRIDABLE;
        if (aVarC == aVar3 && aVarC2 == aVar3) {
            return aVar3;
        }
        i.a aVar4 = i.a.CONFLICT;
        return (aVarC == aVar4 || aVarC2 == aVar4) ? aVar4 : i.a.INCOMPATIBLE;
    }

    private static e0 y(Collection<p40.b> collection, boolean z11, e0 e0Var) {
        if (collection == null) {
            a(91);
        }
        if (e0Var == null) {
            a(92);
        }
        e0 e0Var2 = e0.ABSTRACT;
        for (p40.b bVar : collection) {
            e0 e0VarQ = (z11 && bVar.q() == e0.ABSTRACT) ? e0Var : bVar.q();
            if (e0VarQ.compareTo(e0Var2) < 0) {
                e0Var2 = e0VarQ;
            }
        }
        if (e0Var2 == null) {
            a(93);
        }
        return e0Var2;
    }

    public static Set<p40.b> z(p40.b bVar) {
        if (bVar == null) {
            a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        f(bVar, linkedHashSet);
        return linkedHashSet;
    }

    public i D(p40.a aVar, p40.a aVar2, p40.e eVar) {
        if (aVar == null) {
            a(19);
        }
        if (aVar2 == null) {
            a(20);
        }
        i iVarE = E(aVar, aVar2, eVar, false);
        if (iVarE == null) {
            a(21);
        }
        return iVarE;
    }

    public i E(p40.a aVar, p40.a aVar2, p40.e eVar, boolean z11) {
        if (aVar == null) {
            a(22);
        }
        if (aVar2 == null) {
            a(23);
        }
        i iVarF = F(aVar, aVar2, z11);
        boolean z12 = iVarF.c() == i.a.OVERRIDABLE;
        for (j jVar : f83017e) {
            if (jVar.a() != j.a.CONFLICTS_ONLY && (!z12 || jVar.a() != j.a.SUCCESS_ONLY)) {
                int i11 = h.f83028a[jVar.b(aVar, aVar2, eVar).ordinal()];
                if (i11 == 1) {
                    z12 = true;
                } else if (i11 == 2) {
                    i iVarD = i.d("External condition");
                    if (iVarD == null) {
                        a(24);
                    }
                    return iVarD;
                }
            }
        }
        if (!z12) {
            return iVarF;
        }
        for (j jVar2 : f83017e) {
            if (jVar2.a() == j.a.CONFLICTS_ONLY) {
                int i12 = h.f83028a[jVar2.b(aVar, aVar2, eVar).ordinal()];
                if (i12 == 1) {
                    throw new IllegalStateException("Contract violation in " + jVar2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i12 == 2) {
                    i iVarD2 = i.d("External condition");
                    if (iVarD2 == null) {
                        a(26);
                    }
                    return iVarD2;
                }
            }
        }
        i iVarE = i.e();
        if (iVarE == null) {
            a(27);
        }
        return iVarE;
    }

    public i F(p40.a aVar, p40.a aVar2, boolean z11) {
        if (aVar == null) {
            a(28);
        }
        if (aVar2 == null) {
            a(29);
        }
        i iVarW = w(aVar, aVar2);
        if (iVarW != null) {
            return iVarW;
        }
        List<t0> listG = g(aVar);
        List<t0> listG2 = g(aVar2);
        List<l1> typeParameters = aVar.getTypeParameters();
        List<l1> typeParameters2 = aVar2.getTypeParameters();
        int i11 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i11 < listG.size()) {
                if (!l60.e.f46344a.b(listG.get(i11), listG2.get(i11))) {
                    i iVarD = i.d("Type parameter number mismatch");
                    if (iVarD == null) {
                        a(31);
                    }
                    return iVarD;
                }
                i11++;
            }
            i iVarB = i.b("Type parameter number mismatch");
            if (iVarB == null) {
                a(32);
            }
            return iVarB;
        }
        w1 w1VarL = l(typeParameters, typeParameters2);
        for (int i12 = 0; i12 < typeParameters.size(); i12++) {
            if (!c(typeParameters.get(i12), typeParameters2.get(i12), w1VarL)) {
                i iVarD2 = i.d("Type parameter bounds mismatch");
                if (iVarD2 == null) {
                    a(33);
                }
                return iVarD2;
            }
        }
        while (i11 < listG.size()) {
            if (!d(listG.get(i11), listG2.get(i11), w1VarL)) {
                i iVarD3 = i.d("Value parameter type mismatch");
                if (iVarD3 == null) {
                    a(34);
                }
                return iVarD3;
            }
            i11++;
        }
        if ((aVar instanceof z) && (aVar2 instanceof z) && ((z) aVar).isSuspend() != ((z) aVar2).isSuspend()) {
            i iVarB2 = i.b("Incompatible suspendability");
            if (iVarB2 == null) {
                a(35);
            }
            return iVarB2;
        }
        if (z11) {
            t0 returnType = aVar.getReturnType();
            t0 returnType2 = aVar2.getReturnType();
            if (returnType != null && returnType2 != null && ((!k60.x0.a(returnType2) || !k60.x0.a(returnType)) && !k60.h.f43192a.u(w1VarL, returnType2.P0(), returnType.P0()))) {
                i iVarB3 = i.b("Return type mismatch");
                if (iVarB3 == null) {
                    a(36);
                }
                return iVarB3;
            }
        }
        i iVarE = i.e();
        if (iVarE == null) {
            a(37);
        }
        return iVarE;
    }

    public void v(t50.f fVar, Collection<? extends p40.b> collection, Collection<? extends p40.b> collection2, p40.e eVar, n nVar) {
        if (fVar == null) {
            a(50);
        }
        if (collection == null) {
            a(51);
        }
        if (collection2 == null) {
            a(52);
        }
        if (eVar == null) {
            a(53);
        }
        if (nVar == null) {
            a(54);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator<? extends p40.b> it = collection2.iterator();
        while (it.hasNext()) {
            linkedHashSet.removeAll(o(it.next(), collection, eVar, nVar));
        }
        k(eVar, linkedHashSet, nVar);
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class d implements z30.l<p40.b, p40.a> {
        d() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p40.b invoke(p40.b bVar) {
            return bVar;
        }
    }

    /* JADX INFO: compiled from: OverridingUtil.java */
    static class f implements z30.l<p40.b, p40.a> {
        f() {
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public p40.a invoke(p40.b bVar) {
            return bVar;
        }
    }
}
