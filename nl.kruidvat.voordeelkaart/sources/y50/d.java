package y50;

import k60.e1;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends r<Byte> {
    public d(byte b11) {
        super(Byte.valueOf(b11));
    }

    @Override // y50.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e1 a(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        e1 e1VarU = module.f().u();
        kotlin.jvm.internal.s.h(e1VarU, "getByteType(...)");
        return e1VarU;
    }

    @Override // y50.g
    public String toString() {
        return b().intValue() + ".toByte()";
    }
}
