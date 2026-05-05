package y50;

import java.util.List;
import k60.t0;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t0 f90017c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(List<? extends g<?>> value, t0 type) {
        super(value, new z(type));
        kotlin.jvm.internal.s.i(value, "value");
        kotlin.jvm.internal.s.i(type, "type");
        this.f90017c = type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t0 c(t0 t0Var, h0 it) {
        kotlin.jvm.internal.s.i(it, "it");
        return t0Var;
    }

    public final t0 e() {
        return this.f90017c;
    }
}
