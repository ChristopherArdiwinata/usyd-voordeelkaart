package y50;

import java.util.List;
import k60.t0;
import p40.h0;

/* JADX INFO: compiled from: constantValues.kt */
/* JADX INFO: loaded from: classes5.dex */
public class b extends g<List<? extends g<?>>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z30.l<h0, t0> f90018b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(List<? extends g<?>> value, z30.l<? super h0, ? extends t0> computeType) {
        super(value);
        kotlin.jvm.internal.s.i(value, "value");
        kotlin.jvm.internal.s.i(computeType, "computeType");
        this.f90018b = computeType;
    }

    @Override // y50.g
    public t0 a(h0 module) {
        kotlin.jvm.internal.s.i(module, "module");
        t0 t0VarInvoke = this.f90018b.invoke(module);
        if (!m40.j.d0(t0VarInvoke) && !m40.j.r0(t0VarInvoke)) {
            m40.j.E0(t0VarInvoke);
        }
        return t0VarInvoke;
    }
}
