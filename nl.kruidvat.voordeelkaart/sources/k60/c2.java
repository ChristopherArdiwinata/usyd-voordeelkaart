package k60;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import k60.y1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class c2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f43156f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f43157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z1 f43158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.f f43159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l30.m f43160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j60.g<b, t0> f43161e;

    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0136  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01cf  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final k60.t0 a(k60.t0 r17, k60.i2 r18, java.util.Set<? extends p40.l1> r19, boolean r20) {
            /*
                Method dump skipped, instruction units count: 500
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: k60.c2.a.a(k60.t0, k60.i2, java.util.Set, boolean):k60.t0");
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: TypeParameterUpperBoundEraser.kt */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p40.l1 f43162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i0 f43163b;

        public b(p40.l1 typeParameter, i0 typeAttr) {
            kotlin.jvm.internal.s.i(typeParameter, "typeParameter");
            kotlin.jvm.internal.s.i(typeAttr, "typeAttr");
            this.f43162a = typeParameter;
            this.f43163b = typeAttr;
        }

        public final i0 a() {
            return this.f43163b;
        }

        public final p40.l1 b() {
            return this.f43162a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.jvm.internal.s.e(bVar.f43162a, this.f43162a) && kotlin.jvm.internal.s.e(bVar.f43163b, this.f43163b);
        }

        public int hashCode() {
            int iHashCode = this.f43162a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f43163b.hashCode();
        }

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f43162a + ", typeAttr=" + this.f43163b + ')';
        }
    }

    public c2(h0 projectionComputer, z1 options) {
        kotlin.jvm.internal.s.i(projectionComputer, "projectionComputer");
        kotlin.jvm.internal.s.i(options, "options");
        this.f43157a = projectionComputer;
        this.f43158b = options;
        j60.f fVar = new j60.f("Type parameter upper bound erasure results");
        this.f43159c = fVar;
        this.f43160d = l30.n.b(new a2(this));
        j60.g<b, t0> gVarC = fVar.c(new b2(this));
        kotlin.jvm.internal.s.h(gVarC, "createMemoizedFunction(...)");
        this.f43161e = gVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m60.i c(c2 c2Var) {
        return m60.l.d(m60.k.CANNOT_COMPUTE_ERASED_BOUND, c2Var.toString());
    }

    private final t0 d(i0 i0Var) {
        t0 t0VarD;
        e1 e1VarA = i0Var.a();
        return (e1VarA == null || (t0VarD = p60.d.D(e1VarA)) == null) ? h() : t0VarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 f(c2 c2Var, b bVar) {
        return c2Var.g(bVar.b(), bVar.a());
    }

    private final t0 g(p40.l1 l1Var, i0 i0Var) {
        d2 d2VarA;
        Set<p40.l1> setC = i0Var.c();
        if (setC != null && setC.contains(l1Var.a())) {
            return d(i0Var);
        }
        e1 e1VarO = l1Var.o();
        kotlin.jvm.internal.s.h(e1VarO, "getDefaultType(...)");
        Set<p40.l1> setL = p60.d.l(e1VarO, setC);
        LinkedHashMap linkedHashMap = new LinkedHashMap(f40.k.f(kotlin.collections.r0.e(kotlin.collections.u.y(setL, 10)), 16));
        for (p40.l1 l1Var2 : setL) {
            if (setC == null || !setC.contains(l1Var2)) {
                d2VarA = this.f43157a.a(l1Var2, i0Var, this, e(l1Var2, i0Var.d(l1Var)));
            } else {
                d2VarA = l2.t(l1Var2, i0Var);
                kotlin.jvm.internal.s.h(d2VarA, "makeStarProjection(...)");
            }
            l30.s sVarA = l30.z.a(l1Var2.j(), d2VarA);
            linkedHashMap.put(sVarA.c(), sVarA.d());
        }
        i2 i2VarH = i2.h(y1.a.e(y1.f43300c, linkedHashMap, false, 2, null));
        kotlin.jvm.internal.s.h(i2VarH, "create(...)");
        List<t0> upperBounds = l1Var.getUpperBounds();
        kotlin.jvm.internal.s.h(upperBounds, "getUpperBounds(...)");
        Set<t0> setI = i(i2VarH, upperBounds, i0Var);
        if (setI.isEmpty()) {
            return d(i0Var);
        }
        if (!this.f43158b.a()) {
            if (setI.size() == 1) {
                return (t0) kotlin.collections.u.S0(setI);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
        List listK1 = kotlin.collections.u.k1(setI);
        ArrayList arrayList = new ArrayList(kotlin.collections.u.y(listK1, 10));
        Iterator it = listK1.iterator();
        while (it.hasNext()) {
            arrayList.add(((t0) it.next()).P0());
        }
        return l60.d.a(arrayList);
    }

    private final m60.i h() {
        return (m60.i) this.f43160d.getValue();
    }

    private final Set<t0> i(i2 i2Var, List<? extends t0> list, i0 i0Var) {
        Set setB = kotlin.collections.a1.b();
        for (t0 t0Var : list) {
            p40.h hVarH = t0Var.M0().h();
            if (hVarH instanceof p40.e) {
                setB.add(f43156f.a(t0Var, i2Var, i0Var.c(), this.f43158b.b()));
            } else if (hVarH instanceof p40.l1) {
                Set<p40.l1> setC = i0Var.c();
                if (setC == null || !setC.contains(hVarH)) {
                    List<t0> upperBounds = ((p40.l1) hVarH).getUpperBounds();
                    kotlin.jvm.internal.s.h(upperBounds, "getUpperBounds(...)");
                    setB.addAll(i(i2Var, upperBounds, i0Var));
                } else {
                    setB.add(d(i0Var));
                }
            }
            if (!this.f43158b.a()) {
                break;
            }
        }
        return kotlin.collections.a1.a(setB);
    }

    public final t0 e(p40.l1 typeParameter, i0 typeAttr) {
        kotlin.jvm.internal.s.i(typeParameter, "typeParameter");
        kotlin.jvm.internal.s.i(typeAttr, "typeAttr");
        t0 t0VarInvoke = this.f43161e.invoke(new b(typeParameter, typeAttr));
        kotlin.jvm.internal.s.h(t0VarInvoke, "invoke(...)");
        return t0VarInvoke;
    }

    public /* synthetic */ c2(h0 h0Var, z1 z1Var, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(h0Var, (i11 & 2) != 0 ? new z1(false, false) : z1Var);
    }
}
