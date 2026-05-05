package y50;

import k60.e1;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class x extends r<Short> {
    public x(short s11) {
        super(Short.valueOf(s11));
    }

    @Override // y50.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e1 a(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        e1 e1VarU = module.f().U();
        kotlin.jvm.internal.s.h(e1VarU, "getShortType(...)");
        return e1VarU;
    }

    @Override // y50.g
    public String toString() {
        return b().intValue() + ".toShort()";
    }
}
