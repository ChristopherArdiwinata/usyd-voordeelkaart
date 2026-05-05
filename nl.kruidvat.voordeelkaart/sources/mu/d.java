package mu;

import java.util.Set;

/* JADX INFO: compiled from: ComponentContainer.java */
/* JADX INFO: loaded from: classes4.dex */
public interface d {
    default <T> T a(Class<T> cls) {
        return (T) g(a0.b(cls));
    }

    <T> yv.a<T> b(a0<T> a0Var);

    default <T> Set<T> c(Class<T> cls) {
        return f(a0.b(cls));
    }

    default <T> yv.b<T> d(Class<T> cls) {
        return e(a0.b(cls));
    }

    <T> yv.b<T> e(a0<T> a0Var);

    default <T> Set<T> f(a0<T> a0Var) {
        return h(a0Var).get();
    }

    default <T> T g(a0<T> a0Var) {
        yv.b<T> bVarE = e(a0Var);
        if (bVarE == null) {
            return null;
        }
        return bVarE.get();
    }

    <T> yv.b<Set<T>> h(a0<T> a0Var);

    default <T> yv.a<T> i(Class<T> cls) {
        return b(a0.b(cls));
    }
}
