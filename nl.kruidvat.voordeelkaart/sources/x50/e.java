package x50;

import j60.f;
import j60.n;
import java.util.ArrayList;
import java.util.List;
import k60.a0;
import k60.d2;
import k60.f2;
import k60.g2;
import k60.o0;
import k60.p2;
import k60.t0;
import k60.z0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.h;
import p40.l1;

/* JADX INFO: compiled from: CapturedTypeConstructor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class e {

    /* JADX INFO: compiled from: CapturedTypeConstructor.kt */
    public static final class a extends a0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f86030d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g2 g2Var, boolean z11) {
            super(g2Var);
            this.f86030d = z11;
        }

        @Override // k60.g2
        public boolean b() {
            return this.f86030d;
        }

        @Override // k60.a0, k60.g2
        public d2 e(t0 key) {
            s.i(key, "key");
            d2 d2VarE = super.e(key);
            if (d2VarE == null) {
                return null;
            }
            h hVarH = key.M0().h();
            return e.c(d2VarE, hVarH instanceof l1 ? (l1) hVarH : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d2 c(d2 d2Var, l1 l1Var) {
        if (l1Var == null || d2Var.b() == p2.INVARIANT) {
            return d2Var;
        }
        if (l1Var.k() != d2Var.b()) {
            return new f2(e(d2Var));
        }
        if (!d2Var.a()) {
            return new f2(d2Var.getType());
        }
        n NO_LOCKS = f.f41432e;
        s.h(NO_LOCKS, "NO_LOCKS");
        return new f2(new z0(NO_LOCKS, new d(d2Var)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 d(d2 d2Var) {
        t0 type = d2Var.getType();
        s.h(type, "getType(...)");
        return type;
    }

    public static final t0 e(d2 typeProjection) {
        s.i(typeProjection, "typeProjection");
        return new x50.a(typeProjection, null, false, null, 14, null);
    }

    public static final boolean f(t0 t0Var) {
        s.i(t0Var, "<this>");
        return t0Var.M0() instanceof b;
    }

    public static final g2 g(g2 g2Var, boolean z11) {
        s.i(g2Var, "<this>");
        if (!(g2Var instanceof o0)) {
            return new a(g2Var, z11);
        }
        o0 o0Var = (o0) g2Var;
        l1[] l1VarArrJ = o0Var.j();
        List<l30.s> listY1 = kotlin.collections.n.y1(o0Var.i(), o0Var.j());
        ArrayList arrayList = new ArrayList(u.y(listY1, 10));
        for (l30.s sVar : listY1) {
            arrayList.add(c((d2) sVar.c(), (l1) sVar.d()));
        }
        return new o0(l1VarArrJ, (d2[]) arrayList.toArray(new d2[0]), z11);
    }

    public static /* synthetic */ g2 h(g2 g2Var, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return g(g2Var, z11);
    }
}
