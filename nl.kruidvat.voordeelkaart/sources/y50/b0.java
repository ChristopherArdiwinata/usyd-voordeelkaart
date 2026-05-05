package y50;

import k60.e1;
import k60.t0;
import m40.p;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends f0<Byte> {
    public b0(byte b11) {
        super(Byte.valueOf(b11));
    }

    @Override // y50.g
    public t0 a(h0 module) {
        e1 e1VarO;
        kotlin.jvm.internal.s.i(module, "module");
        p40.e eVarB = p40.y.b(module, p.a.D0);
        return (eVarB == null || (e1VarO = eVarB.o()) == null) ? m60.l.d(m60.k.NOT_FOUND_UNSIGNED_TYPE, "UByte") : e1VarO;
    }

    @Override // y50.g
    public String toString() {
        return b().intValue() + ".toUByte()";
    }
}
