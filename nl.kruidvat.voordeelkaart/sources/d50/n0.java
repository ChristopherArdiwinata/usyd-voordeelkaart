package d50;

import java.util.Map;

/* JADX INFO: compiled from: JavaNullabilityAnnotationSettings.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class n0<T> implements l0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<t50.c, T> f23185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j60.f f23186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j60.h<t50.c, T> f23187d;

    /* JADX WARN: Multi-variable type inference failed */
    public n0(Map<t50.c, ? extends T> states) {
        kotlin.jvm.internal.s.i(states, "states");
        this.f23185b = states;
        j60.f fVar = new j60.f("Java nullability annotation states");
        this.f23186c = fVar;
        j60.h<t50.c, T> hVarI = fVar.i(new m0(this));
        kotlin.jvm.internal.s.h(hVarI, "createMemoizedFunctionWithNullableValues(...)");
        this.f23187d = hVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(n0 n0Var, t50.c cVar) {
        kotlin.jvm.internal.s.f(cVar);
        return t50.e.a(cVar, n0Var.f23185b);
    }

    @Override // d50.l0
    public T a(t50.c fqName) {
        kotlin.jvm.internal.s.i(fqName, "fqName");
        return this.f23187d.invoke(fqName);
    }
}
