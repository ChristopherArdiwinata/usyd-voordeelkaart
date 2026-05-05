package y50;

import k60.e1;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class m extends g<Float> {
    public m(float f11) {
        super(Float.valueOf(f11));
    }

    @Override // y50.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e1 a(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        e1 e1VarC = module.f().C();
        kotlin.jvm.internal.s.h(e1VarC, "getFloatType(...)");
        return e1VarC;
    }

    @Override // y50.g
    public String toString() {
        return b().floatValue() + ".toFloat()";
    }
}
