package y50;

import k60.e1;
import k60.t0;
import m40.p;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends f0<Long> {
    public d0(long j11) {
        super(Long.valueOf(j11));
    }

    @Override // y50.g
    public t0 a(h0 module) {
        e1 e1VarO;
        kotlin.jvm.internal.s.i(module, "module");
        p40.e eVarB = p40.y.b(module, p.a.G0);
        return (eVarB == null || (e1VarO = eVarB.o()) == null) ? m60.l.d(m60.k.NOT_FOUND_UNSIGNED_TYPE, "ULong") : e1VarO;
    }

    @Override // y50.g
    public String toString() {
        return b().longValue() + ".toULong()";
    }
}
