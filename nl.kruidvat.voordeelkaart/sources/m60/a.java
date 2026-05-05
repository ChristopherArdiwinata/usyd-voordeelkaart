package m60;

import java.util.List;
import k60.g2;
import k60.i2;
import kotlin.collections.a1;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import p40.e0;
import p40.g1;
import p40.h0;
import p40.t;

/* JADX INFO: compiled from: ErrorClassDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends s40.k {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(t50.f name) {
        s.i(name, "name");
        l lVar = l.f49483a;
        h0 h0VarI = lVar.i();
        e0 e0Var = e0.OPEN;
        p40.f fVar = p40.f.CLASS;
        List listN = u.n();
        g1 g1Var = g1.f60915a;
        super(h0VarI, name, e0Var, fVar, listN, g1Var, false, j60.f.f41432e);
        s40.i iVarM1 = s40.i.m1(this, q40.h.f62446x0.b(), true, g1Var);
        iVarM1.p1(u.n(), t.f60943e);
        s.h(iVarM1, "apply(...)");
        h hVar = h.SCOPE_FOR_ERROR_CLASS;
        String string = iVarM1.getName().toString();
        s.h(string, "toString(...)");
        d60.k kVarB = l.b(hVar, string, "");
        k kVar = k.ERROR_CLASS;
        iVarM1.f1(new i(lVar.e(kVar, new String[0]), kVarB, kVar, null, false, new String[0], 24, null));
        J0(kVarB, a1.c(iVarM1), iVarM1);
    }

    @Override // s40.a, p40.i1
    /* JADX INFO: renamed from: F0 */
    public p40.e c(i2 substitutor) {
        s.i(substitutor, "substitutor");
        return this;
    }

    @Override // s40.a, s40.z
    public d60.k e0(g2 typeSubstitution, l60.g kotlinTypeRefiner) {
        s.i(typeSubstitution, "typeSubstitution");
        s.i(kotlinTypeRefiner, "kotlinTypeRefiner");
        h hVar = h.SCOPE_FOR_ERROR_CLASS;
        String string = getName().toString();
        s.h(string, "toString(...)");
        return l.b(hVar, string, typeSubstitution.toString());
    }

    @Override // s40.k
    public String toString() {
        String strB = getName().b();
        s.h(strB, "asString(...)");
        return strB;
    }
}
