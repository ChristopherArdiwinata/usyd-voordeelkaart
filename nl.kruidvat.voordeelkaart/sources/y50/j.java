package y50;

import k60.e1;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends g<Double> {
    public j(double d11) {
        super(Double.valueOf(d11));
    }

    @Override // y50.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e1 a(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        e1 e1VarA = module.f().A();
        kotlin.jvm.internal.s.h(e1VarA, "getDoubleType(...)");
        return e1VarA;
    }

    @Override // y50.g
    public String toString() {
        return b().doubleValue() + ".toDouble()";
    }
}
