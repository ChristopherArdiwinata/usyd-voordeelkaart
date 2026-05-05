package y50;

import k60.e1;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class y extends g<String> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String value) {
        super(value);
        kotlin.jvm.internal.s.i(value, "value");
    }

    @Override // y50.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e1 a(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        e1 e1VarX = module.f().X();
        kotlin.jvm.internal.s.h(e1VarX, "getStringType(...)");
        return e1VarX;
    }

    @Override // y50.g
    public String toString() {
        return '\"' + b() + '\"';
    }
}
