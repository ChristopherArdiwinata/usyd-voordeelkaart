package androidx.camera.core.impl;

import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Config.java */
/* JADX INFO: loaded from: classes.dex */
public interface k {

    /* JADX INFO: compiled from: Config.java */
    public static abstract class a<T> {
        a() {
        }

        public static <T> a<T> a(String str, Class<?> cls) {
            return b(str, cls, null);
        }

        public static <T> a<T> b(String str, Class<?> cls, Object obj) {
            return new androidx.camera.core.impl.c(str, cls, obj);
        }

        public abstract String c();

        public abstract Object d();

        public abstract Class<T> e();
    }

    /* JADX INFO: compiled from: Config.java */
    public interface b {
        boolean a(a<?> aVar);
    }

    /* JADX INFO: compiled from: Config.java */
    public enum c {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    static boolean D(c cVar, c cVar2) {
        c cVar3 = c.REQUIRED;
        return cVar == cVar3 && cVar2 == cVar3;
    }

    static void L(s sVar, k kVar, k kVar2, a<?> aVar) {
        if (!Objects.equals(aVar, q.f4001u)) {
            sVar.q(aVar, kVar2.h(aVar), kVar2.a(aVar));
            return;
        }
        u1.c cVar = (u1.c) kVar2.g(aVar, null);
        sVar.q(aVar, kVar2.h(aVar), j1.t.a((u1.c) kVar.g(aVar, null), cVar));
    }

    static k X(k kVar, k kVar2) {
        if (kVar == null && kVar2 == null) {
            return t.i0();
        }
        s sVarL0 = kVar2 != null ? s.l0(kVar2) : s.k0();
        if (kVar != null) {
            Iterator<a<?>> it = kVar.e().iterator();
            while (it.hasNext()) {
                L(sVarL0, kVar2, kVar, it.next());
            }
        }
        return t.j0(sVarL0);
    }

    <ValueT> ValueT a(a<ValueT> aVar);

    boolean b(a<?> aVar);

    void c(String str, b bVar);

    <ValueT> ValueT d(a<ValueT> aVar, c cVar);

    Set<a<?>> e();

    Set<c> f(a<?> aVar);

    <ValueT> ValueT g(a<ValueT> aVar, ValueT valuet);

    c h(a<?> aVar);
}
