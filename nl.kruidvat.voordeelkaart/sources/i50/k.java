package i50;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k60.c2;
import k60.d1;
import k60.d2;
import k60.e1;
import k60.k0;
import k60.t0;
import k60.t1;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import v50.n;
import v50.y;
import x60.r;

/* JADX INFO: compiled from: RawType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends k0 implements d1 {
    private k(e1 e1Var, e1 e1Var2, boolean z11) {
        super(e1Var, e1Var2);
        if (z11) {
            return;
        }
        l60.e.f46344a.c(e1Var, e1Var2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence a1(String it) {
        s.i(it, "it");
        return "(raw) " + it;
    }

    private static final boolean b1(String str, String str2) {
        return s.e(str, r.H0(str2, "out ")) || s.e(str2, "*");
    }

    private static final List<String> c1(n nVar, t0 t0Var) {
        List<d2> listK0 = t0Var.K0();
        ArrayList arrayList = new ArrayList(u.y(listK0, 10));
        Iterator<T> it = listK0.iterator();
        while (it.hasNext()) {
            arrayList.add(nVar.T((d2) it.next()));
        }
        return arrayList;
    }

    private static final String d1(String str, String str2) {
        if (!r.a0(str, '<', false, 2, null)) {
            return str;
        }
        return r.g1(str, '<', null, 2, null) + '<' + str2 + '>' + r.c1(str, '>', null, 2, null);
    }

    @Override // k60.k0
    public e1 T0() {
        return U0();
    }

    @Override // k60.k0
    public String W0(n renderer, y options) {
        s.i(renderer, "renderer");
        s.i(options, "options");
        String strS = renderer.S(U0());
        String strS2 = renderer.S(V0());
        if (options.i()) {
            return "raw (" + strS + ".." + strS2 + ')';
        }
        if (V0().K0().isEmpty()) {
            return renderer.P(strS, strS2, p60.d.n(this));
        }
        List<String> listC1 = c1(renderer, U0());
        List<String> listC12 = c1(renderer, V0());
        String strC0 = u.C0(listC1, ", ", null, null, 0, null, j.f36602a, 30, null);
        List<l30.s> listU1 = u.u1(listC1, listC12);
        if (listU1 == null || !listU1.isEmpty()) {
            for (l30.s sVar : listU1) {
                if (!b1((String) sVar.c(), (String) sVar.d())) {
                    break;
                }
            }
            strS2 = d1(strS2, strC0);
        } else {
            strS2 = d1(strS2, strC0);
        }
        String strD1 = d1(strS, strC0);
        return s.e(strD1, strS2) ? strD1 : renderer.P(strD1, strS2, p60.d.n(this));
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
    public k Q0(boolean z11) {
        return new k(U0().Q0(z11), V0().Q0(z11));
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
    public k0 W0(l60.g kotlinTypeRefiner) {
        s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        t0 t0VarA = kotlinTypeRefiner.a(U0());
        s.g(t0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        t0 t0VarA2 = kotlinTypeRefiner.a(V0());
        s.g(t0VarA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new k((e1) t0VarA, (e1) t0VarA2, true);
    }

    @Override // k60.o2
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public k S0(t1 newAttributes) {
        s.i(newAttributes, "newAttributes");
        return new k(U0().S0(newAttributes), V0().S0(newAttributes));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // k60.k0, k60.t0
    public d60.k m() {
        p40.h hVarH = M0().h();
        c2 c2Var = null;
        Object[] objArr = 0;
        p40.e eVar = hVarH instanceof p40.e ? (p40.e) hVarH : null;
        if (eVar != null) {
            d60.k kVarD = eVar.D(new i(c2Var, 1, objArr == true ? 1 : 0));
            s.h(kVarD, "getMemberScope(...)");
            return kVarD;
        }
        throw new IllegalStateException(("Incorrect classifier: " + M0().h()).toString());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(e1 lowerBound, e1 upperBound) {
        this(lowerBound, upperBound, false);
        s.i(lowerBound, "lowerBound");
        s.i(upperBound, "upperBound");
    }
}
