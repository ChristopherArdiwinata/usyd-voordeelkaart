package p40;

import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleException;

/* JADX INFO: compiled from: InvalidModuleException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g0<c0> f60901a = new g0<>("InvalidModuleNotifier");

    public static final void a(h0 h0Var) {
        kotlin.jvm.internal.s.i(h0Var, "<this>");
        c0 c0Var = (c0) h0Var.E(f60901a);
        if (c0Var != null) {
            c0Var.a(h0Var);
            return;
        }
        throw new InvalidModuleException("Accessing invalid module descriptor " + h0Var);
    }
}
