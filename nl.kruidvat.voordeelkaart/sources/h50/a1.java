package h50;

import h50.t0;
import java.util.Collection;
import java.util.List;
import p40.l1;
import p40.s1;

/* JADX INFO: compiled from: LazyJavaStaticScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a1 extends t0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a1(g50.k c11) {
        super(c11, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.s.i(c11, "c");
    }

    @Override // h50.t0
    protected void C(t50.f name, Collection<p40.y0> result) {
        kotlin.jvm.internal.s.i(name, "name");
        kotlin.jvm.internal.s.i(result, "result");
    }

    @Override // h50.t0
    protected p40.b1 O() {
        return null;
    }

    @Override // h50.t0
    protected t0.a Y(k50.r method, List<? extends l1> methodTypeParameters, k60.t0 returnType, List<? extends s1> valueParameters) {
        kotlin.jvm.internal.s.i(method, "method");
        kotlin.jvm.internal.s.i(methodTypeParameters, "methodTypeParameters");
        kotlin.jvm.internal.s.i(returnType, "returnType");
        kotlin.jvm.internal.s.i(valueParameters, "valueParameters");
        return new t0.a(returnType, null, valueParameters, methodTypeParameters, false, kotlin.collections.u.n());
    }
}
