package v50;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k60.d2;
import k60.e1;
import k60.i1;
import k60.k0;
import k60.l2;
import k60.n1;
import k60.o2;
import k60.p2;
import k60.q2;
import k60.s0;
import k60.t0;
import k60.x1;
import kotlin.NoWhenBranchMatchedException;
import m40.p;
import p40.a1;
import p40.b;
import p40.b1;
import p40.k1;
import p40.l1;
import p40.m0;
import p40.n0;
import p40.p1;
import p40.s1;
import p40.t1;
import p40.u0;
import p40.w0;
import p40.x0;
import p40.y0;
import p40.z0;
import v50.n;
import y50.t;

/* JADX INFO: compiled from: DescriptorRendererImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class w extends n implements y {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final b0 f80216m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final l30.m f80217n;

    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    private final class a implements p40.o<l30.j0, StringBuilder> {

        /* JADX INFO: renamed from: v50.w$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
        public static final /* synthetic */ class C1177a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f80219a;

            static {
                int[] iArr = new int[g0.values().length];
                try {
                    iArr[g0.PRETTY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[g0.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[g0.NONE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f80219a = iArr;
            }
        }

        public a() {
        }

        private final void t(x0 x0Var, StringBuilder sb2, String str) throws IOException {
            int i11 = C1177a.f80219a[w.this.S0().ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    p(x0Var, sb2);
                    return;
                } else {
                    if (i11 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return;
                }
            }
            w.this.z1(x0Var, sb2);
            sb2.append(str + " for ");
            w wVar = w.this;
            y0 y0VarT = x0Var.T();
            kotlin.jvm.internal.s.h(y0VarT, "getCorrespondingProperty(...)");
            wVar.m2(y0VarT, sb2);
        }

        public void A(s1 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            w.this.G2(descriptor, true, builder, true);
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 a(s1 s1Var, StringBuilder sb2) {
            A(s1Var, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 b(b1 b1Var, StringBuilder sb2) {
            x(b1Var, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 c(l1 l1Var, StringBuilder sb2) {
            z(l1Var, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 d(u0 u0Var, StringBuilder sb2) {
            s(u0Var, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 e(p40.e eVar, StringBuilder sb2) throws IOException {
            n(eVar, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 f(a1 a1Var, StringBuilder sb2) throws IOException {
            w(a1Var, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 g(k1 k1Var, StringBuilder sb2) {
            y(k1Var, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 h(p40.h0 h0Var, StringBuilder sb2) {
            q(h0Var, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 i(y0 y0Var, StringBuilder sb2) throws IOException {
            u(y0Var, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 j(n0 n0Var, StringBuilder sb2) {
            r(n0Var, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 k(p40.l lVar, StringBuilder sb2) throws IOException {
            o(lVar, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 l(p40.z zVar, StringBuilder sb2) throws IOException {
            p(zVar, sb2);
            return l30.j0.f45804a;
        }

        @Override // p40.o
        public /* bridge */ /* synthetic */ l30.j0 m(z0 z0Var, StringBuilder sb2) throws IOException {
            v(z0Var, sb2);
            return l30.j0.f45804a;
        }

        public void n(p40.e descriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            w.this.F1(descriptor, builder);
        }

        public void o(p40.l constructorDescriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.s.i(constructorDescriptor, "constructorDescriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            w.this.K1(constructorDescriptor, builder);
        }

        public void p(p40.z descriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            w.this.U1(descriptor, builder);
        }

        public void q(p40.h0 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            w.this.e2(descriptor, builder, true);
        }

        public void r(n0 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            w.this.i2(descriptor, builder);
        }

        public void s(u0 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            w.this.k2(descriptor, builder);
        }

        public void u(y0 descriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            w.this.m2(descriptor, builder);
        }

        public void v(z0 descriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            t(descriptor, builder, "getter");
        }

        public void w(a1 descriptor, StringBuilder builder) throws IOException {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            t(descriptor, builder, "setter");
        }

        public void x(b1 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            builder.append(descriptor.getName());
        }

        public void y(k1 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            w.this.v2(descriptor, builder);
        }

        public void z(l1 descriptor, StringBuilder builder) {
            kotlin.jvm.internal.s.i(descriptor, "descriptor");
            kotlin.jvm.internal.s.i(builder, "builder");
            w.this.B2(descriptor, builder, true);
        }
    }

    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f80220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f80221b;

        static {
            int[] iArr = new int[h0.values().length];
            try {
                iArr[h0.PLAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[h0.HTML.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f80220a = iArr;
            int[] iArr2 = new int[f0.values().length];
            try {
                iArr2[f0.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[f0.ONLY_NON_SYNTHESIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[f0.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f80221b = iArr2;
        }
    }

    /* JADX INFO: compiled from: DescriptorRendererImpl.kt */
    static final /* synthetic */ class c extends kotlin.jvm.internal.p implements z30.l<String, String> {
        c(Object obj) {
            super(1, obj, w.class, "escape", "escape(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final String invoke(String p02) {
            kotlin.jvm.internal.s.i(p02, "p0");
            return ((w) this.receiver).t0(p02);
        }
    }

    public w(b0 options) {
        kotlin.jvm.internal.s.i(options, "options");
        this.f80216m = options;
        options.p0();
        this.f80217n = l30.n.b(new o(this));
    }

    private final void A1(p40.z zVar, StringBuilder sb2) {
        boolean z11;
        boolean z12 = false;
        if (zVar.h0()) {
            Collection<? extends p40.z> collectionD = zVar.d();
            kotlin.jvm.internal.s.h(collectionD, "getOverriddenDescriptors(...)");
            Collection<? extends p40.z> collection = collectionD;
            if (!collection.isEmpty()) {
                Iterator<T> it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((p40.z) it.next()).h0()) {
                        if (x0()) {
                            break;
                        }
                    }
                }
                z11 = false;
            }
            z11 = true;
        } else {
            z11 = false;
        }
        if (zVar.G0()) {
            Collection<? extends p40.z> collectionD2 = zVar.d();
            kotlin.jvm.internal.s.h(collectionD2, "getOverriddenDescriptors(...)");
            Collection<? extends p40.z> collection2 = collectionD2;
            if (collection2.isEmpty()) {
                z12 = true;
            } else {
                Iterator<T> it2 = collection2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    } else if (((p40.z) it2.next()).G0()) {
                        if (x0()) {
                            break;
                        }
                    }
                }
            }
        }
        d2(sb2, zVar.y(), "tailrec");
        u2(zVar, sb2);
        d2(sb2, zVar.h(), "inline");
        d2(sb2, z12, "infix");
        d2(sb2, z11, "operator");
    }

    static /* synthetic */ void A2(w wVar, StringBuilder sb2, t0 t0Var, x1 x1Var, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            x1Var = t0Var.M0();
        }
        wVar.z2(sb2, t0Var, x1Var);
    }

    private final List<String> B1(q40.c cVar) {
        p40.d dVarZ;
        List<s1> listI;
        Map<t50.f, y50.g<?>> mapA = cVar.a();
        List listN = null;
        p40.e eVarL = Y0() ? a60.e.l(cVar) : null;
        if (eVarL != null && (dVarZ = eVarL.z()) != null && (listI = dVarZ.i()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (((s1) obj).y0()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.u.y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((s1) it.next()).getName());
            }
            listN = arrayList2;
        }
        if (listN == null) {
            listN = kotlin.collections.u.n();
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listN) {
            if (!mapA.containsKey((t50.f) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(kotlin.collections.u.y(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((t50.f) it2.next()).b() + " = ...");
        }
        Set<Map.Entry<t50.f, y50.g<?>>> setEntrySet = mapA.entrySet();
        ArrayList arrayList5 = new ArrayList(kotlin.collections.u.y(setEntrySet, 10));
        Iterator<T> it3 = setEntrySet.iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            t50.f fVar = (t50.f) entry.getKey();
            y50.g<?> gVar = (y50.g) entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(fVar.b());
            sb2.append(" = ");
            sb2.append(!listN.contains(fVar) ? J1(gVar) : "...");
            arrayList5.add(sb2.toString());
        }
        return kotlin.collections.u.X0(kotlin.collections.u.P0(arrayList4, arrayList5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B2(l1 l1Var, StringBuilder sb2, boolean z11) {
        if (z11) {
            sb2.append(w1());
        }
        if (m1()) {
            sb2.append("/*");
            sb2.append(l1Var.getIndex());
            sb2.append("*/ ");
        }
        d2(sb2, l1Var.v(), "reified");
        String strC = l1Var.k().c();
        boolean z12 = true;
        d2(sb2, strC.length() > 0, strC);
        D1(this, sb2, l1Var, null, 2, null);
        e2(l1Var, sb2, z11);
        int size = l1Var.getUpperBounds().size();
        if ((size > 1 && !z11) || size == 1) {
            t0 next = l1Var.getUpperBounds().iterator().next();
            if (!m40.j.k0(next)) {
                sb2.append(" : ");
                kotlin.jvm.internal.s.f(next);
                sb2.append(S(next));
            }
        } else if (z11) {
            for (t0 t0Var : l1Var.getUpperBounds()) {
                if (!m40.j.k0(t0Var)) {
                    if (z12) {
                        sb2.append(" : ");
                    } else {
                        sb2.append(" & ");
                    }
                    kotlin.jvm.internal.s.f(t0Var);
                    sb2.append(S(t0Var));
                    z12 = false;
                }
            }
        }
        if (z11) {
            sb2.append(s1());
        }
    }

    private final void C1(StringBuilder sb2, q40.a aVar, q40.e eVar) {
        if (L0().contains(x.ANNOTATIONS)) {
            Set<t50.c> setH = aVar instanceof t0 ? h() : E0();
            z30.l<q40.c, Boolean> lVarY0 = y0();
            for (q40.c cVar : aVar.getAnnotations()) {
                if (!kotlin.collections.u.h0(setH, cVar.e()) && !v1(cVar) && (lVarY0 == null || lVarY0.invoke(cVar).booleanValue())) {
                    sb2.append(N(cVar, eVar));
                    if (D0()) {
                        sb2.append('\n');
                    } else {
                        sb2.append(" ");
                    }
                }
            }
        }
    }

    private final void C2(StringBuilder sb2, List<? extends l1> list) {
        Iterator<? extends l1> it = list.iterator();
        while (it.hasNext()) {
            B2(it.next(), sb2, false);
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
    }

    static /* synthetic */ void D1(w wVar, StringBuilder sb2, q40.a aVar, q40.e eVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            eVar = null;
        }
        wVar.C1(sb2, aVar, eVar);
    }

    private final void D2(List<? extends l1> list, StringBuilder sb2, boolean z11) {
        if (r1() || list.isEmpty()) {
            return;
        }
        sb2.append(w1());
        C2(sb2, list);
        sb2.append(s1());
        if (z11) {
            sb2.append(" ");
        }
    }

    private final void E1(p40.i iVar, StringBuilder sb2) {
        List<l1> listP = iVar.p();
        kotlin.jvm.internal.s.h(listP, "getDeclaredTypeParameters(...)");
        List<l1> parameters = iVar.j().getParameters();
        kotlin.jvm.internal.s.h(parameters, "getParameters(...)");
        if (m1() && iVar.w() && parameters.size() > listP.size()) {
            sb2.append(" /*captured type parameters: ");
            C2(sb2, parameters.subList(listP.size(), parameters.size()));
            sb2.append("*/");
        }
    }

    private final void E2(t1 t1Var, StringBuilder sb2, boolean z11) {
        if (z11 || !(t1Var instanceof s1)) {
            sb2.append(X1(t1Var.K() ? "var" : "val"));
            sb2.append(" ");
        }
    }

    private final w F0() {
        return (w) this.f80217n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F1(p40.e eVar, StringBuilder sb2) throws IOException {
        p40.d dVarZ;
        boolean z11 = eVar.getKind() == p40.f.ENUM_ENTRY;
        if (!g1()) {
            List<b1> listW = eVar.W();
            kotlin.jvm.internal.s.h(listW, "getContextReceivers(...)");
            M1(listW, sb2);
            D1(this, sb2, eVar, null, 2, null);
            if (!z11) {
                p40.u visibility = eVar.getVisibility();
                kotlin.jvm.internal.s.h(visibility, "getVisibility(...)");
                J2(visibility, sb2);
            }
            if ((eVar.getKind() != p40.f.INTERFACE || eVar.q() != p40.e0.ABSTRACT) && (!eVar.getKind().b() || eVar.q() != p40.e0.FINAL)) {
                p40.e0 e0VarQ = eVar.q();
                kotlin.jvm.internal.s.h(e0VarQ, "getModality(...)");
                b2(e0VarQ, sb2, u1(eVar));
            }
            Z1(eVar, sb2);
            d2(sb2, L0().contains(x.INNER) && eVar.w(), "inner");
            d2(sb2, L0().contains(x.DATA) && eVar.H0(), "data");
            d2(sb2, L0().contains(x.INLINE) && eVar.h(), "inline");
            d2(sb2, L0().contains(x.VALUE) && eVar.r(), "value");
            d2(sb2, L0().contains(x.FUN) && eVar.b0(), "fun");
            G1(eVar, sb2);
        }
        if (w50.i.x(eVar)) {
            I1(eVar, sb2);
        } else {
            if (!g1()) {
                r2(sb2);
            }
            e2(eVar, sb2, true);
        }
        if (z11) {
            return;
        }
        List<l1> listP = eVar.p();
        kotlin.jvm.internal.s.h(listP, "getDeclaredTypeParameters(...)");
        D2(listP, sb2, false);
        E1(eVar, sb2);
        if (!eVar.getKind().b() && A0() && (dVarZ = eVar.z()) != null) {
            sb2.append(" ");
            D1(this, sb2, dVarZ, null, 2, null);
            p40.u visibility2 = dVarZ.getVisibility();
            kotlin.jvm.internal.s.h(visibility2, "getVisibility(...)");
            J2(visibility2, sb2);
            sb2.append(X1("constructor"));
            List<s1> listI = dVarZ.i();
            kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
            H2(listI, dVarZ.d0(), sb2);
        }
        s2(eVar, sb2);
        K2(listP, sb2);
    }

    static /* synthetic */ void F2(w wVar, t1 t1Var, StringBuilder sb2, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        wVar.E2(t1Var, sb2, z11);
    }

    private final void G1(p40.e eVar, StringBuilder sb2) {
        sb2.append(X1(n.f80192a.a(eVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G2(p40.s1 r9, boolean r10, java.lang.StringBuilder r11, boolean r12) {
        /*
            r8 = this;
            if (r12 == 0) goto L10
            java.lang.String r2 = "value-parameter"
            java.lang.String r2 = r8.X1(r2)
            r11.append(r2)
            java.lang.String r2 = " "
            r11.append(r2)
        L10:
            boolean r2 = r8.m1()
            if (r2 == 0) goto L27
            java.lang.String r2 = "/*"
            r11.append(r2)
            int r2 = r9.getIndex()
            r11.append(r2)
        */
        //  java.lang.String r2 = "*/ "
        /*
            r11.append(r2)
        L27:
            r4 = 2
            r5 = 0
            r3 = 0
            r0 = r8
            r2 = r9
            r1 = r11
            D1(r0, r1, r2, r3, r4, r5)
            boolean r2 = r9.m0()
            java.lang.String r3 = "crossinline"
            r8.d2(r11, r2, r3)
            boolean r2 = r9.l0()
            java.lang.String r3 = "noinline"
            r8.d2(r11, r2, r3)
            boolean r2 = r8.b1()
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L60
            p40.a r2 = r9.b()
            boolean r3 = r2 instanceof p40.d
            if (r3 == 0) goto L55
            p40.d r2 = (p40.d) r2
            goto L56
        L55:
            r2 = 0
        L56:
            if (r2 == 0) goto L60
            boolean r2 = r2.Z()
            if (r2 != r7) goto L60
            r5 = r7
            goto L61
        L60:
            r5 = r6
        L61:
            if (r5 == 0) goto L6c
            boolean r2 = r8.w0()
            java.lang.String r3 = "actual"
            r8.d2(r11, r2, r3)
        L6c:
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r0.I2(r1, r2, r3, r4, r5)
            z30.l r0 = r8.C0()
            if (r0 == 0) goto L8c
            boolean r0 = r8.i()
            if (r0 == 0) goto L85
            boolean r0 = r9.y0()
            goto L89
        L85:
            boolean r0 = a60.e.f(r9)
        L89:
            if (r0 == 0) goto L8c
            r6 = r7
        L8c:
            if (r6 == 0) goto Laf
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = " = "
            r0.append(r2)
            z30.l r2 = r8.C0()
            kotlin.jvm.internal.s.f(r2)
            java.lang.Object r2 = r2.invoke(r9)
            java.lang.String r2 = (java.lang.String) r2
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r11.append(r0)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v50.w.G2(p40.s1, boolean, java.lang.StringBuilder, boolean):void");
    }

    private final void H2(Collection<? extends s1> collection, boolean z11, StringBuilder sb2) {
        boolean zM2 = M2(z11);
        int size = collection.size();
        l1().b(size, sb2);
        int i11 = 0;
        for (s1 s1Var : collection) {
            l1().a(s1Var, i11, size, sb2);
            G2(s1Var, zM2, sb2, false);
            l1().c(s1Var, i11, size, sb2);
            i11++;
        }
        l1().d(size, sb2);
    }

    private final void I1(p40.m mVar, StringBuilder sb2) {
        if (V0()) {
            if (g1()) {
                sb2.append("companion object");
            }
            r2(sb2);
            p40.m mVarB = mVar.b();
            if (mVarB != null) {
                sb2.append("of ");
                t50.f name = mVarB.getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                sb2.append(R(name, false));
            }
        }
        if (m1() || !kotlin.jvm.internal.s.e(mVar.getName(), t50.h.f71112d)) {
            if (!g1()) {
                r2(sb2);
            }
            t50.f name2 = mVar.getName();
            kotlin.jvm.internal.s.h(name2, "getName(...)");
            sb2.append(R(name2, true));
        }
    }

    private final void I2(t1 t1Var, boolean z11, StringBuilder sb2, boolean z12, boolean z13) {
        t0 type = t1Var.getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        s1 s1Var = t1Var instanceof s1 ? (s1) t1Var : null;
        t0 t0VarQ0 = s1Var != null ? s1Var.q0() : null;
        t0 t0Var = t0VarQ0 == null ? type : t0VarQ0;
        d2(sb2, t0VarQ0 != null, "vararg");
        if (z13 || (z12 && !g1())) {
            E2(t1Var, sb2, z13);
        }
        if (z11) {
            e2(t1Var, sb2, z12);
            sb2.append(": ");
        }
        sb2.append(S(t0Var));
        W1(t1Var, sb2);
        if (!m1() || t0VarQ0 == null) {
            return;
        }
        sb2.append(" /*");
        sb2.append(S(type));
        sb2.append("*/");
    }

    private final String J1(y50.g<?> gVar) {
        z30.l<y50.g<?>, String> lVarP = this.f80216m.P();
        if (lVarP != null) {
            return lVarP.invoke(gVar);
        }
        if (gVar instanceof y50.b) {
            List<? extends y50.g<?>> listB = ((y50.b) gVar).b();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listB.iterator();
            while (it.hasNext()) {
                String strJ1 = J1((y50.g) it.next());
                if (strJ1 != null) {
                    arrayList.add(strJ1);
                }
            }
            return kotlin.collections.u.C0(arrayList, ", ", "{", "}", 0, null, null, 56, null);
        }
        if (gVar instanceof y50.a) {
            return x60.r.H0(n.O(this, ((y50.a) gVar).b(), null, 2, null), "@");
        }
        if (!(gVar instanceof y50.t)) {
            return gVar.toString();
        }
        t.b bVarB = ((y50.t) gVar).b();
        if (bVarB instanceof t.b.a) {
            return ((t.b.a) bVarB).a() + "::class";
        }
        if (!(bVarB instanceof t.b.C1315b)) {
            throw new NoWhenBranchMatchedException();
        }
        t.b.C1315b c1315b = (t.b.C1315b) bVarB;
        String strA = c1315b.b().a().a();
        for (int i11 = 0; i11 < c1315b.a(); i11++) {
            strA = "kotlin.Array<" + strA + '>';
        }
        return strA + "::class";
    }

    private final boolean J2(p40.u uVar, StringBuilder sb2) {
        if (!L0().contains(x.VISIBILITY)) {
            return false;
        }
        if (M0()) {
            uVar = uVar.f();
        }
        if (!a1() && kotlin.jvm.internal.s.e(uVar, p40.t.f60950l)) {
            return false;
        }
        sb2.append(X1(uVar.c()));
        sb2.append(" ");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K1(p40.l r18, java.lang.StringBuilder r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v50.w.K1(p40.l, java.lang.StringBuilder):void");
    }

    private final void K2(List<? extends l1> list, StringBuilder sb2) throws IOException {
        if (r1()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        for (l1 l1Var : list) {
            List<t0> upperBounds = l1Var.getUpperBounds();
            kotlin.jvm.internal.s.h(upperBounds, "getUpperBounds(...)");
            for (t0 t0Var : kotlin.collections.u.j0(upperBounds, 1)) {
                StringBuilder sb3 = new StringBuilder();
                t50.f name = l1Var.getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                sb3.append(R(name, false));
                sb3.append(" : ");
                kotlin.jvm.internal.s.f(t0Var);
                sb3.append(S(t0Var));
                arrayList.add(sb3.toString());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        sb2.append(" ");
        sb2.append(X1("where"));
        sb2.append(" ");
        kotlin.collections.g0.z0(arrayList, sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : ", ", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? null : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence L1(s1 s1Var) {
        return "";
    }

    private final boolean L2(t0 t0Var) {
        if (!m40.i.p(t0Var)) {
            return false;
        }
        List<d2> listK0 = t0Var.K0();
        if (listK0 != null && listK0.isEmpty()) {
            return true;
        }
        Iterator<T> it = listK0.iterator();
        while (it.hasNext()) {
            if (((d2) it.next()).a()) {
                return false;
            }
        }
        return true;
    }

    private final void M1(List<? extends b1> list, StringBuilder sb2) {
        if (list.isEmpty()) {
            return;
        }
        sb2.append("context(");
        int i11 = 0;
        for (b1 b1Var : list) {
            int i12 = i11 + 1;
            C1(sb2, b1Var, q40.e.RECEIVER);
            t0 type = b1Var.getType();
            kotlin.jvm.internal.s.h(type, "getType(...)");
            sb2.append(S1(type));
            if (i11 == kotlin.collections.u.p(list)) {
                sb2.append(") ");
            } else {
                sb2.append(", ");
            }
            i11 = i12;
        }
    }

    private final boolean M2(boolean z11) {
        int i11 = b.f80221b[P0().ordinal()];
        if (i11 == 1) {
            return true;
        }
        if (i11 == 2) {
            return !z11;
        }
        if (i11 == 3) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final void N1(StringBuilder sb2, t0 t0Var) {
        D1(this, sb2, t0Var, null, 2, null);
        k60.z zVar = t0Var instanceof k60.z ? (k60.z) t0Var : null;
        e1 e1VarY0 = zVar != null ? zVar.Y0() : null;
        if (k60.x0.a(t0Var)) {
            if (p60.d.z(t0Var) && R0()) {
                sb2.append(O1(m60.l.f49483a.p(t0Var)));
            } else {
                if (!(t0Var instanceof m60.i) || K0()) {
                    sb2.append(t0Var.M0().toString());
                } else {
                    sb2.append(((m60.i) t0Var).V0());
                }
                sb2.append(w2(t0Var.K0()));
            }
        } else if (t0Var instanceof n1) {
            sb2.append(((n1) t0Var).V0().toString());
        } else if (e1VarY0 instanceof n1) {
            sb2.append(((n1) e1VarY0).V0().toString());
        } else {
            A2(this, sb2, t0Var, null, 2, null);
            l30.j0 j0Var = l30.j0.f45804a;
        }
        if (t0Var.N0()) {
            sb2.append("?");
        }
        if (i1.c(t0Var)) {
            sb2.append(" & Any");
        }
    }

    private final String O1(String str) {
        int i11 = b.f80220a[h1().ordinal()];
        if (i11 == 1) {
            return str;
        }
        if (i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    private final void P1(StringBuilder sb2, k60.a aVar) {
        h0 h0VarH1 = h1();
        h0 h0Var = h0.HTML;
        if (h0VarH1 == h0Var) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* ");
        sb2.append("= ");
        g2(sb2, aVar.C());
        sb2.append(" */");
        if (h1() == h0Var) {
            sb2.append("</i></font>");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Q1(w wVar, m40.j jVar) {
        v50.b bVarB0 = wVar.B0();
        p40.e eVarX = jVar.x();
        kotlin.jvm.internal.s.h(eVarX, "getCollection(...)");
        return x60.r.h1(bVarB0.a(eVarX, wVar), "Collection", null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String R1(w wVar, m40.j jVar) {
        v50.b bVarB0 = wVar.B0();
        p40.e eVarJ = jVar.j();
        kotlin.jvm.internal.s.h(eVarJ, "getArray(...)");
        return x60.r.h1(bVarB0.a(eVarJ, wVar), "Array", null, 2, null);
    }

    private final String S1(t0 t0Var) {
        String strS = S(t0Var);
        if ((!L2(t0Var) || l2.l(t0Var)) && !(t0Var instanceof k60.z)) {
            return strS;
        }
        return '(' + strS + ')';
    }

    private final String T1(List<t50.f> list) {
        return t0(j0.g(list));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U1(p40.z zVar, StringBuilder sb2) throws IOException {
        p40.z zVar2;
        StringBuilder sb3;
        if (g1()) {
            zVar2 = zVar;
            sb3 = sb2;
        } else {
            if (f1()) {
                zVar2 = zVar;
                sb3 = sb2;
            } else {
                List<b1> listU0 = zVar.u0();
                kotlin.jvm.internal.s.h(listU0, "getContextReceiverParameters(...)");
                M1(listU0, sb2);
                zVar2 = zVar;
                sb3 = sb2;
                D1(this, sb3, zVar2, null, 2, null);
                p40.u visibility = zVar2.getVisibility();
                kotlin.jvm.internal.s.h(visibility, "getVisibility(...)");
                J2(visibility, sb3);
                c2(zVar2, sb3);
                if (G0()) {
                    Z1(zVar2, sb3);
                }
                h2(zVar2, sb3);
                if (G0()) {
                    A1(zVar2, sb3);
                } else {
                    u2(zVar2, sb3);
                }
                Y1(zVar2, sb3);
                if (m1()) {
                    if (zVar2.B0()) {
                        sb3.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if (zVar2.E0()) {
                        sb3.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            sb3.append(X1("fun"));
            sb3.append(" ");
            List<l1> typeParameters = zVar2.getTypeParameters();
            kotlin.jvm.internal.s.h(typeParameters, "getTypeParameters(...)");
            D2(typeParameters, sb3, true);
            o2(zVar2, sb3);
        }
        e2(zVar2, sb3, true);
        List<s1> listI = zVar2.i();
        kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
        H2(listI, zVar2.d0(), sb3);
        p2(zVar2, sb3);
        t0 returnType = zVar2.getReturnType();
        if (!p1() && (k1() || returnType == null || !m40.j.D0(returnType))) {
            sb3.append(": ");
            sb3.append(returnType == null ? "[NULL]" : S(returnType));
        }
        List<l1> typeParameters2 = zVar2.getTypeParameters();
        kotlin.jvm.internal.s.h(typeParameters2, "getTypeParameters(...)");
        K2(typeParameters2, sb3);
    }

    private final void V1(StringBuilder sb2, t0 t0Var) {
        t50.f fVarD;
        int length = sb2.length();
        D1(F0(), sb2, t0Var, null, 2, null);
        boolean z11 = sb2.length() != length;
        t0 t0VarK = m40.i.k(t0Var);
        List<t0> listE = m40.i.e(t0Var);
        boolean zS = m40.i.s(t0Var);
        boolean zN0 = t0Var.N0();
        boolean z12 = zN0 || (z11 && t0VarK != null);
        if (z12) {
            if (zS) {
                sb2.insert(length, '(');
            } else {
                if (z11) {
                    x60.a.c(x60.r.p1(sb2));
                    if (sb2.charAt(x60.r.i0(sb2) - 1) != ')') {
                        sb2.insert(x60.r.i0(sb2), "()");
                    }
                }
                sb2.append("(");
            }
        }
        d2(sb2, zS, "suspend");
        if (!listE.isEmpty()) {
            sb2.append("context(");
            Iterator<t0> it = listE.subList(0, kotlin.collections.u.p(listE)).iterator();
            while (it.hasNext()) {
                f2(sb2, it.next());
                sb2.append(", ");
            }
            f2(sb2, (t0) kotlin.collections.u.E0(listE));
            sb2.append(") ");
        }
        if (t0VarK != null) {
            boolean z13 = (L2(t0VarK) && !t0VarK.N0()) || t1(t0VarK) || (t0VarK instanceof k60.z);
            if (z13) {
                sb2.append("(");
            }
            f2(sb2, t0VarK);
            if (z13) {
                sb2.append(")");
            }
            sb2.append(".");
        }
        sb2.append("(");
        if (!m40.i.n(t0Var) || t0Var.K0().size() > 1) {
            int i11 = 0;
            for (d2 d2Var : m40.i.m(t0Var)) {
                int i12 = i11 + 1;
                if (i11 > 0) {
                    sb2.append(", ");
                }
                if (Q0()) {
                    t0 type = d2Var.getType();
                    kotlin.jvm.internal.s.h(type, "getType(...)");
                    fVarD = m40.i.d(type);
                } else {
                    fVarD = null;
                }
                if (fVarD != null) {
                    sb2.append(R(fVarD, false));
                    sb2.append(": ");
                }
                sb2.append(T(d2Var));
                i11 = i12;
            }
        } else {
            sb2.append("???");
        }
        sb2.append(") ");
        sb2.append(s0());
        sb2.append(" ");
        f2(sb2, m40.i.l(t0Var));
        if (z12) {
            sb2.append(")");
        }
        if (zN0) {
            sb2.append("?");
        }
    }

    private final void W1(t1 t1Var, StringBuilder sb2) {
        y50.g<?> gVarK0;
        String strJ1;
        if (!J0() || (gVarK0 = t1Var.k0()) == null || (strJ1 = J1(gVarK0)) == null) {
            return;
        }
        sb2.append(" = ");
        sb2.append(t0(strJ1));
    }

    private final String X1(String str) {
        int i11 = b.f80220a[h1().ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (!z0()) {
                return "<b>" + str + "</b>";
            }
        }
        return str;
    }

    private final void Y1(p40.b bVar, StringBuilder sb2) {
        if (L0().contains(x.MEMBER_KIND) && m1() && bVar.getKind() != b.a.DECLARATION) {
            sb2.append("/*");
            sb2.append(s60.a.f(bVar.getKind().name()));
            sb2.append("*/ ");
        }
    }

    private final void Z1(p40.d0 d0Var, StringBuilder sb2) {
        d2(sb2, d0Var.X(), "external");
        boolean z11 = false;
        d2(sb2, L0().contains(x.EXPECT) && d0Var.g0(), "expect");
        if (L0().contains(x.ACTUAL) && d0Var.V()) {
            z11 = true;
        }
        d2(sb2, z11, "actual");
    }

    private final void b2(p40.e0 e0Var, StringBuilder sb2, p40.e0 e0Var2) {
        if (Z0() || e0Var != e0Var2) {
            d2(sb2, L0().contains(x.MODALITY), s60.a.f(e0Var.name()));
        }
    }

    private final void c2(p40.b bVar, StringBuilder sb2) {
        if (w50.i.J(bVar) && bVar.q() == p40.e0.FINAL) {
            return;
        }
        if (O0() == e0.RENDER_OVERRIDE && bVar.q() == p40.e0.OPEN && x1(bVar)) {
            return;
        }
        p40.e0 e0VarQ = bVar.q();
        kotlin.jvm.internal.s.h(e0VarQ, "getModality(...)");
        b2(e0VarQ, sb2, u1(bVar));
    }

    private final void d2(StringBuilder sb2, boolean z11, String str) {
        if (z11) {
            sb2.append(X1(str));
            sb2.append(" ");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e2(p40.m mVar, StringBuilder sb2, boolean z11) {
        t50.f name = mVar.getName();
        kotlin.jvm.internal.s.h(name, "getName(...)");
        sb2.append(R(name, z11));
    }

    private final void f2(StringBuilder sb2, t0 t0Var) {
        o2 o2VarP0 = t0Var.P0();
        k60.a aVar = o2VarP0 instanceof k60.a ? (k60.a) o2VarP0 : null;
        if (aVar == null) {
            g2(sb2, t0Var);
            return;
        }
        if (c1()) {
            g2(sb2, aVar.C());
            if (U0()) {
                y1(sb2, aVar);
                return;
            }
            return;
        }
        g2(sb2, aVar.Y0());
        if (d1()) {
            P1(sb2, aVar);
        }
    }

    private final void g2(StringBuilder sb2, t0 t0Var) {
        if ((t0Var instanceof q2) && i() && !((q2) t0Var).R0()) {
            sb2.append("<Not computed yet>");
            return;
        }
        o2 o2VarP0 = t0Var.P0();
        if (o2VarP0 instanceof k0) {
            sb2.append(((k0) o2VarP0).W0(this, this));
        } else {
            if (!(o2VarP0 instanceof e1)) {
                throw new NoWhenBranchMatchedException();
            }
            q2(sb2, (e1) o2VarP0);
        }
    }

    private final void h2(p40.b bVar, StringBuilder sb2) {
        if (L0().contains(x.OVERRIDE) && x1(bVar) && O0() != e0.RENDER_OPEN) {
            d2(sb2, true, "override");
            if (m1()) {
                sb2.append("/*");
                sb2.append(bVar.d().size());
                sb2.append("*/ ");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i2(n0 n0Var, StringBuilder sb2) {
        j2(n0Var.e(), "package-fragment", sb2);
        if (i()) {
            sb2.append(" in ");
            e2(n0Var.b(), sb2, false);
        }
    }

    private final void j2(t50.c cVar, String str, StringBuilder sb2) {
        sb2.append(X1(str));
        String strQ = Q(cVar.i());
        if (strQ.length() > 0) {
            sb2.append(" ");
            sb2.append(strQ);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k2(u0 u0Var, StringBuilder sb2) {
        j2(u0Var.e(), "package", sb2);
        if (i()) {
            sb2.append(" in context of ");
            e2(u0Var.A0(), sb2, false);
        }
    }

    private final void l2(StringBuilder sb2, w0 w0Var) {
        w0 w0VarC = w0Var.c();
        if (w0VarC != null) {
            l2(sb2, w0VarC);
            sb2.append(com.modiface.mfecommon.utils.h.f20778d);
            t50.f name = w0Var.b().getName();
            kotlin.jvm.internal.s.h(name, "getName(...)");
            sb2.append(R(name, false));
        } else {
            x1 x1VarJ = w0Var.b().j();
            kotlin.jvm.internal.s.h(x1VarJ, "getTypeConstructor(...)");
            sb2.append(x2(x1VarJ));
        }
        sb2.append(w2(w0Var.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m2(y0 y0Var, StringBuilder sb2) throws IOException {
        y0 y0Var2;
        StringBuilder sb3;
        if (g1()) {
            y0Var2 = y0Var;
            sb3 = sb2;
        } else {
            if (!f1()) {
                List<b1> listU0 = y0Var.u0();
                kotlin.jvm.internal.s.h(listU0, "getContextReceiverParameters(...)");
                M1(listU0, sb2);
                n2(y0Var, sb2);
                p40.u visibility = y0Var.getVisibility();
                kotlin.jvm.internal.s.h(visibility, "getVisibility(...)");
                J2(visibility, sb2);
                boolean z11 = false;
                d2(sb2, L0().contains(x.CONST) && y0Var.isConst(), "const");
                Z1(y0Var, sb2);
                c2(y0Var, sb2);
                h2(y0Var, sb2);
                if (L0().contains(x.LATEINIT) && y0Var.w0()) {
                    z11 = true;
                }
                d2(sb2, z11, "lateinit");
                Y1(y0Var, sb2);
            }
            y0Var2 = y0Var;
            sb3 = sb2;
            F2(this, y0Var2, sb3, false, 4, null);
            List<l1> typeParameters = y0Var2.getTypeParameters();
            kotlin.jvm.internal.s.h(typeParameters, "getTypeParameters(...)");
            D2(typeParameters, sb3, true);
            o2(y0Var2, sb3);
        }
        e2(y0Var2, sb3, true);
        sb3.append(": ");
        t0 type = y0Var2.getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        sb3.append(S(type));
        p2(y0Var2, sb3);
        W1(y0Var2, sb3);
        List<l1> typeParameters2 = y0Var2.getTypeParameters();
        kotlin.jvm.internal.s.h(typeParameters2, "getTypeParameters(...)");
        K2(typeParameters2, sb3);
    }

    private final void n2(y0 y0Var, StringBuilder sb2) {
        if (L0().contains(x.ANNOTATIONS)) {
            D1(this, sb2, y0Var, null, 2, null);
            p40.w wVarT0 = y0Var.t0();
            if (wVarT0 != null) {
                C1(sb2, wVarT0, q40.e.FIELD);
            }
            p40.w wVarN = y0Var.N();
            if (wVarN != null) {
                C1(sb2, wVarN, q40.e.PROPERTY_DELEGATE_FIELD);
            }
            if (S0() == g0.NONE) {
                z0 getter = y0Var.getGetter();
                if (getter != null) {
                    C1(sb2, getter, q40.e.PROPERTY_GETTER);
                }
                a1 setter = y0Var.getSetter();
                if (setter != null) {
                    C1(sb2, setter, q40.e.PROPERTY_SETTER);
                    List<s1> listI = setter.i();
                    kotlin.jvm.internal.s.h(listI, "getValueParameters(...)");
                    s1 s1Var = (s1) kotlin.collections.u.T0(listI);
                    kotlin.jvm.internal.s.f(s1Var);
                    C1(sb2, s1Var, q40.e.SETTER_PARAMETER);
                }
            }
        }
    }

    private final void o2(p40.a aVar, StringBuilder sb2) {
        b1 b1VarM = aVar.M();
        if (b1VarM != null) {
            C1(sb2, b1VarM, q40.e.RECEIVER);
            t0 type = b1VarM.getType();
            kotlin.jvm.internal.s.h(type, "getType(...)");
            sb2.append(S1(type));
            sb2.append(".");
        }
    }

    private final void p0(StringBuilder sb2, p40.m mVar) {
        p40.m mVarB;
        String name;
        if ((mVar instanceof n0) || (mVar instanceof u0) || (mVarB = mVar.b()) == null || (mVarB instanceof p40.h0)) {
            return;
        }
        sb2.append(" ");
        sb2.append(a2("defined in"));
        sb2.append(" ");
        t50.d dVarM = w50.i.m(mVarB);
        kotlin.jvm.internal.s.h(dVarM, "getFqName(...)");
        sb2.append(dVarM.e() ? "root package" : Q(dVarM));
        if (o1() && (mVarB instanceof n0) && (mVar instanceof p40.p) && (name = ((p40.p) mVar).g().b().getName()) != null) {
            sb2.append(" ");
            sb2.append(a2("in file"));
            sb2.append(" ");
            sb2.append(name);
        }
    }

    private final void p2(p40.a aVar, StringBuilder sb2) {
        b1 b1VarM;
        if (T0() && (b1VarM = aVar.M()) != null) {
            sb2.append(" on ");
            t0 type = b1VarM.getType();
            kotlin.jvm.internal.s.h(type, "getType(...)");
            sb2.append(S(type));
        }
    }

    private final void q0(StringBuilder sb2, List<? extends d2> list) throws IOException {
        kotlin.collections.g0.z0(list, sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : ", ", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? null : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : new s(this));
    }

    private final void q2(StringBuilder sb2, e1 e1Var) {
        if (kotlin.jvm.internal.s.e(e1Var, l2.f43219b) || l2.k(e1Var)) {
            sb2.append("???");
            return;
        }
        if (m60.l.o(e1Var)) {
            if (!j1()) {
                sb2.append("???");
                return;
            }
            x1 x1VarM0 = e1Var.M0();
            kotlin.jvm.internal.s.g(x1VarM0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
            sb2.append(O1(((m60.j) x1VarM0).c(0)));
            return;
        }
        if (k60.x0.a(e1Var)) {
            N1(sb2, e1Var);
        } else if (L2(e1Var)) {
            V1(sb2, e1Var);
        } else {
            N1(sb2, e1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence r0(w wVar, d2 it) {
        kotlin.jvm.internal.s.i(it, "it");
        if (it.a()) {
            return "*";
        }
        t0 type = it.getType();
        kotlin.jvm.internal.s.h(type, "getType(...)");
        String strS = wVar.S(type);
        if (it.b() == p2.INVARIANT) {
            return strS;
        }
        return it.b() + ' ' + strS;
    }

    private final void r2(StringBuilder sb2) {
        int length = sb2.length();
        if (length == 0 || sb2.charAt(length - 1) != ' ') {
            sb2.append(' ');
        }
    }

    private final String s0() {
        int i11 = b.f80220a[h1().ordinal()];
        if (i11 == 1) {
            return t0("->");
        }
        if (i11 == 2) {
            return "&rarr;";
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String s1() {
        return t0(">");
    }

    private final void s2(p40.e eVar, StringBuilder sb2) throws IOException {
        if (q1() || m40.j.o0(eVar.o())) {
            return;
        }
        Collection<t0> collectionM = eVar.j().m();
        kotlin.jvm.internal.s.h(collectionM, "getSupertypes(...)");
        if (collectionM.isEmpty()) {
            return;
        }
        if (collectionM.size() == 1 && m40.j.c0(collectionM.iterator().next())) {
            return;
        }
        r2(sb2);
        sb2.append(": ");
        kotlin.collections.g0.z0(collectionM, sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : ", ", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? null : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : new u(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String t0(String str) {
        return h1().b(str);
    }

    private final boolean t1(t0 t0Var) {
        return m40.i.s(t0Var) || !t0Var.getAnnotations().isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence t2(w wVar, t0 t0Var) {
        kotlin.jvm.internal.s.f(t0Var);
        return wVar.S(t0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w u0(w wVar) {
        n nVarU = wVar.U(v.f80215a);
        kotlin.jvm.internal.s.g(nVarU, "null cannot be cast to non-null type org.jetbrains.kotlin.renderer.DescriptorRendererImpl");
        return (w) nVarU;
    }

    private final p40.e0 u1(p40.d0 d0Var) {
        if (d0Var instanceof p40.e) {
            return ((p40.e) d0Var).getKind() == p40.f.INTERFACE ? p40.e0.ABSTRACT : p40.e0.FINAL;
        }
        p40.m mVarB = d0Var.b();
        p40.e eVar = mVarB instanceof p40.e ? (p40.e) mVarB : null;
        if (eVar == null) {
            return p40.e0.FINAL;
        }
        if (!(d0Var instanceof p40.b)) {
            return p40.e0.FINAL;
        }
        p40.b bVar = (p40.b) d0Var;
        Collection<? extends p40.b> collectionD = bVar.d();
        kotlin.jvm.internal.s.h(collectionD, "getOverriddenDescriptors(...)");
        if (!collectionD.isEmpty() && eVar.q() != p40.e0.FINAL) {
            return p40.e0.OPEN;
        }
        if (eVar.getKind() != p40.f.INTERFACE || kotlin.jvm.internal.s.e(bVar.getVisibility(), p40.t.f60939a)) {
            return p40.e0.FINAL;
        }
        p40.e0 e0VarQ = bVar.q();
        p40.e0 e0Var = p40.e0.ABSTRACT;
        return e0VarQ == e0Var ? e0Var : p40.e0.OPEN;
    }

    private final void u2(p40.z zVar, StringBuilder sb2) {
        d2(sb2, zVar.isSuspend(), "suspend");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v0(y withOptions) {
        kotlin.jvm.internal.s.i(withOptions, "$this$withOptions");
        withOptions.k(kotlin.collections.a1.l(withOptions.h(), kotlin.collections.u.q(p.a.C, p.a.D)));
        return l30.j0.f45804a;
    }

    private final boolean v1(q40.c cVar) {
        return kotlin.jvm.internal.s.e(cVar.e(), p.a.E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v2(k1 k1Var, StringBuilder sb2) {
        D1(this, sb2, k1Var, null, 2, null);
        p40.u visibility = k1Var.getVisibility();
        kotlin.jvm.internal.s.h(visibility, "getVisibility(...)");
        J2(visibility, sb2);
        Z1(k1Var, sb2);
        sb2.append(X1("typealias"));
        sb2.append(" ");
        e2(k1Var, sb2, true);
        List<l1> listP = k1Var.p();
        kotlin.jvm.internal.s.h(listP, "getDeclaredTypeParameters(...)");
        D2(listP, sb2, false);
        E1(k1Var, sb2);
        sb2.append(" = ");
        sb2.append(S(k1Var.o0()));
    }

    private final String w1() {
        return t0("<");
    }

    private final boolean x1(p40.b bVar) {
        return !bVar.d().isEmpty();
    }

    private final void y1(StringBuilder sb2, k60.a aVar) {
        h0 h0VarH1 = h1();
        h0 h0Var = h0.HTML;
        if (h0VarH1 == h0Var) {
            sb2.append("<font color=\"808080\"><i>");
        }
        sb2.append(" /* ");
        sb2.append("from: ");
        g2(sb2, aVar.Y0());
        sb2.append(" */");
        if (h1() == h0Var) {
            sb2.append("</i></font>");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object y2(t0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return it instanceof n1 ? ((n1) it).V0() : it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z1(x0 x0Var, StringBuilder sb2) {
        Z1(x0Var, sb2);
    }

    private final void z2(StringBuilder sb2, t0 t0Var, x1 x1Var) {
        w0 w0VarD = p1.d(t0Var);
        if (w0VarD != null) {
            l2(sb2, w0VarD);
        } else {
            sb2.append(x2(x1Var));
            sb2.append(w2(t0Var.K0()));
        }
    }

    public boolean A0() {
        return this.f80216m.y();
    }

    public v50.b B0() {
        return this.f80216m.z();
    }

    public z30.l<s1, String> C0() {
        return this.f80216m.A();
    }

    public boolean D0() {
        return this.f80216m.B();
    }

    public Set<t50.c> E0() {
        return this.f80216m.C();
    }

    public boolean G0() {
        return this.f80216m.D();
    }

    public boolean H0() {
        return this.f80216m.E();
    }

    public String H1(p40.h klass) {
        kotlin.jvm.internal.s.i(klass, "klass");
        return m60.l.m(klass) ? klass.j().toString() : B0().a(klass, this);
    }

    public boolean I0() {
        return this.f80216m.F();
    }

    public boolean J0() {
        return this.f80216m.G();
    }

    public boolean K0() {
        return this.f80216m.H();
    }

    public Set<x> L0() {
        return this.f80216m.I();
    }

    @Override // v50.n
    public String M(p40.m declarationDescriptor) {
        kotlin.jvm.internal.s.i(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb2 = new StringBuilder();
        declarationDescriptor.r0(new a(), sb2);
        if (n1()) {
            p0(sb2, declarationDescriptor);
        }
        return sb2.toString();
    }

    public boolean M0() {
        return this.f80216m.J();
    }

    @Override // v50.n
    public String N(q40.c annotation, q40.e eVar) throws IOException {
        kotlin.jvm.internal.s.i(annotation, "annotation");
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        if (eVar != null) {
            sb2.append(eVar.b() + ':');
        }
        t0 type = annotation.getType();
        sb2.append(S(type));
        if (H0()) {
            List<String> listB1 = B1(annotation);
            if (I0() || !listB1.isEmpty()) {
                kotlin.collections.g0.z0(listB1, sb2, (R.styleable.AppCompatTheme_windowMinWidthMajor & 2) != 0 ? ", " : ", ", (R.styleable.AppCompatTheme_windowMinWidthMajor & 4) != 0 ? "" : "(", (R.styleable.AppCompatTheme_windowMinWidthMajor & 8) == 0 ? ")" : "", (R.styleable.AppCompatTheme_windowMinWidthMajor & 16) != 0 ? -1 : 0, (R.styleable.AppCompatTheme_windowMinWidthMajor & 32) != 0 ? "..." : null, (R.styleable.AppCompatTheme_windowMinWidthMajor & 64) != 0 ? null : null);
            }
        }
        if (m1() && (k60.x0.a(type) || (type.M0().h() instanceof m0.b))) {
            sb2.append(" /* annotation class not found */");
        }
        return sb2.toString();
    }

    public final b0 N0() {
        return this.f80216m;
    }

    public e0 O0() {
        return this.f80216m.K();
    }

    @Override // v50.n
    public String P(String lowerRendered, String upperRendered, m40.j builtIns) {
        kotlin.jvm.internal.s.i(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.s.i(upperRendered, "upperRendered");
        kotlin.jvm.internal.s.i(builtIns, "builtIns");
        if (j0.j(lowerRendered, upperRendered)) {
            if (!x60.r.V(upperRendered, "(", false, 2, null)) {
                return lowerRendered + '!';
            }
            return '(' + lowerRendered + ")!";
        }
        String strD = j0.d(lowerRendered, upperRendered, new p(this, builtIns), new q(this, builtIns), new c(this));
        if (strD != null) {
            return strD;
        }
        return '(' + lowerRendered + ".." + upperRendered + ')';
    }

    public f0 P0() {
        return this.f80216m.L();
    }

    @Override // v50.n
    public String Q(t50.d fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return T1(fqName.h());
    }

    public boolean Q0() {
        return this.f80216m.M();
    }

    @Override // v50.n
    public String R(t50.f name, boolean z11) {
        kotlin.jvm.internal.s.i(name, "name");
        String strT0 = t0(j0.c(name));
        if (!z0() || h1() != h0.HTML || !z11) {
            return strT0;
        }
        return "<b>" + strT0 + "</b>";
    }

    public boolean R0() {
        return this.f80216m.N();
    }

    @Override // v50.n
    public String S(t0 type) {
        kotlin.jvm.internal.s.i(type, "type");
        StringBuilder sb2 = new StringBuilder();
        f2(sb2, i1().invoke(type));
        return sb2.toString();
    }

    public g0 S0() {
        return this.f80216m.O();
    }

    @Override // v50.n
    public String T(d2 typeProjection) throws IOException {
        kotlin.jvm.internal.s.i(typeProjection, "typeProjection");
        StringBuilder sb2 = new StringBuilder();
        q0(sb2, kotlin.collections.u.e(typeProjection));
        return sb2.toString();
    }

    public boolean T0() {
        return this.f80216m.Q();
    }

    public boolean U0() {
        return this.f80216m.R();
    }

    public boolean V0() {
        return this.f80216m.S();
    }

    public boolean W0() {
        return this.f80216m.T();
    }

    public boolean X0() {
        return this.f80216m.U();
    }

    public boolean Y0() {
        return this.f80216m.V();
    }

    public boolean Z0() {
        return this.f80216m.W();
    }

    @Override // v50.y
    public void a(f0 f0Var) {
        kotlin.jvm.internal.s.i(f0Var, "<set-?>");
        this.f80216m.a(f0Var);
    }

    public boolean a1() {
        return this.f80216m.X();
    }

    public String a2(String message) {
        kotlin.jvm.internal.s.i(message, "message");
        int i11 = b.f80220a[h1().ordinal()];
        if (i11 == 1) {
            return message;
        }
        if (i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "<i>" + message + "</i>";
    }

    @Override // v50.y
    public void b(boolean z11) {
        this.f80216m.b(z11);
    }

    public boolean b1() {
        return this.f80216m.Y();
    }

    @Override // v50.y
    public void c(boolean z11) {
        this.f80216m.c(z11);
    }

    public boolean c1() {
        return this.f80216m.Z();
    }

    @Override // v50.y
    public boolean d() {
        return this.f80216m.d();
    }

    public boolean d1() {
        return this.f80216m.a0();
    }

    @Override // v50.y
    public void e(boolean z11) {
        this.f80216m.e(z11);
    }

    public boolean e1() {
        return this.f80216m.b0();
    }

    @Override // v50.y
    public void f(boolean z11) {
        this.f80216m.f(z11);
    }

    public boolean f1() {
        return this.f80216m.c0();
    }

    @Override // v50.y
    public void g(h0 h0Var) {
        kotlin.jvm.internal.s.i(h0Var, "<set-?>");
        this.f80216m.g(h0Var);
    }

    public boolean g1() {
        return this.f80216m.d0();
    }

    @Override // v50.y
    public Set<t50.c> h() {
        return this.f80216m.h();
    }

    public h0 h1() {
        return this.f80216m.e0();
    }

    @Override // v50.y
    public boolean i() {
        return this.f80216m.i();
    }

    public z30.l<t0, t0> i1() {
        return this.f80216m.f0();
    }

    @Override // v50.y
    public v50.a j() {
        return this.f80216m.j();
    }

    public boolean j1() {
        return this.f80216m.g0();
    }

    @Override // v50.y
    public void k(Set<t50.c> set) {
        kotlin.jvm.internal.s.i(set, "<set-?>");
        this.f80216m.k(set);
    }

    public boolean k1() {
        return this.f80216m.h0();
    }

    @Override // v50.y
    public void l(v50.b bVar) {
        kotlin.jvm.internal.s.i(bVar, "<set-?>");
        this.f80216m.l(bVar);
    }

    public n.b l1() {
        return this.f80216m.i0();
    }

    @Override // v50.y
    public void m(Set<? extends x> set) {
        kotlin.jvm.internal.s.i(set, "<set-?>");
        this.f80216m.m(set);
    }

    public boolean m1() {
        return this.f80216m.j0();
    }

    @Override // v50.y
    public void n(boolean z11) {
        this.f80216m.n(z11);
    }

    public boolean n1() {
        return this.f80216m.k0();
    }

    @Override // v50.y
    public void o(boolean z11) {
        this.f80216m.o(z11);
    }

    public boolean o1() {
        return this.f80216m.l0();
    }

    @Override // v50.y
    public void p(boolean z11) {
        this.f80216m.p(z11);
    }

    public boolean p1() {
        return this.f80216m.m0();
    }

    public boolean q1() {
        return this.f80216m.n0();
    }

    public boolean r1() {
        return this.f80216m.o0();
    }

    public boolean w0() {
        return this.f80216m.u();
    }

    public String w2(List<? extends d2> typeArguments) throws IOException {
        kotlin.jvm.internal.s.i(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(w1());
        q0(sb2, typeArguments);
        sb2.append(s1());
        return sb2.toString();
    }

    public boolean x0() {
        return this.f80216m.v();
    }

    public String x2(x1 typeConstructor) {
        kotlin.jvm.internal.s.i(typeConstructor, "typeConstructor");
        p40.h hVarH = typeConstructor.h();
        if ((hVarH instanceof l1) || (hVarH instanceof p40.e) || (hVarH instanceof k1)) {
            return H1(hVarH);
        }
        if (hVarH == null) {
            return typeConstructor instanceof s0 ? ((s0) typeConstructor).n(r.f80211a) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + hVarH.getClass()).toString());
    }

    public z30.l<q40.c, Boolean> y0() {
        return this.f80216m.w();
    }

    public boolean z0() {
        return this.f80216m.x();
    }
}
