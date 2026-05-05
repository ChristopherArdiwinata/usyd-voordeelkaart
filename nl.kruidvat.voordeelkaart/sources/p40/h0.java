package p40;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: ModuleDescriptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface h0 extends m {

    /* JADX INFO: compiled from: ModuleDescriptor.kt */
    public static final class a {
        public static <R, D> R a(h0 h0Var, o<R, D> visitor, D d11) {
            kotlin.jvm.internal.s.i(visitor, "visitor");
            return visitor.h(h0Var, d11);
        }

        public static m b(h0 h0Var) {
            return null;
        }
    }

    <T> T E(g0<T> g0Var);

    m40.j f();

    Collection<t50.c> n(t50.c cVar, z30.l<? super t50.f, Boolean> lVar);

    u0 p0(t50.c cVar);

    boolean v0(h0 h0Var);

    List<h0> x0();
}
