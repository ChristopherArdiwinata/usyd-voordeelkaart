package aj0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.function.Function;

/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Function f2362a = new Function() { // from class: aj0.a
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return e.a(obj);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Function f2363b = new Function() { // from class: aj0.b
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return e.c(obj);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Function f2364c = new Function() { // from class: aj0.c
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return e.d(obj);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Function f2365d = new Function() { // from class: aj0.d
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return e.b(obj);
        }
    };

    public static /* synthetic */ Object a(Object obj) {
        return new ArrayList();
    }

    public static /* synthetic */ Object b(Object obj) {
        return new IdentityHashMap();
    }

    public static /* synthetic */ Object c(Object obj) {
        return new HashSet();
    }

    public static /* synthetic */ Object d(Object obj) {
        return new HashMap();
    }

    public static <T, K, V> Function<T, IdentityHashMap<K, V>> e() {
        return f2365d;
    }
}
