package y50;

import k60.e1;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class u extends r<Long> {
    public u(long j11) {
        super(Long.valueOf(j11));
    }

    @Override // y50.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e1 a(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        e1 e1VarG = module.f().G();
        kotlin.jvm.internal.s.h(e1VarG, "getLongType(...)");
        return e1VarG;
    }

    @Override // y50.g
    public String toString() {
        return b().longValue() + ".toLong()";
    }
}
