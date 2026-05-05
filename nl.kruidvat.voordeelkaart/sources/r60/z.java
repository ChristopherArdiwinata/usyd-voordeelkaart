package r60;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ArrayMapOwner.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<String, Integer> f64811a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f64812b = new AtomicInteger(0);

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(z zVar, String it) {
        kotlin.jvm.internal.s.i(it, "it");
        return zVar.f64812b.getAndIncrement();
    }

    public final Map<String, Integer> b() {
        return this.f64811a;
    }

    public abstract int c(ConcurrentHashMap<String, Integer> concurrentHashMap, String str, z30.l<? super String, Integer> lVar);

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends V, KK extends K> n<K, V, T> d(g40.d<KK> kClass) {
        kotlin.jvm.internal.s.i(kClass, "kClass");
        return new n<>(e(kClass));
    }

    public final <T extends K> int e(g40.d<T> kClass) {
        kotlin.jvm.internal.s.i(kClass, "kClass");
        String strT = kClass.t();
        kotlin.jvm.internal.s.f(strT);
        return f(strT);
    }

    public final int f(String keyQualifiedName) {
        kotlin.jvm.internal.s.i(keyQualifiedName, "keyQualifiedName");
        return c(this.f64811a, keyQualifiedName, new y(this));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Collection<Integer> h() {
        Collection<Integer> collectionValues = this.f64811a.values();
        kotlin.jvm.internal.s.h(collectionValues, "<get-values>(...)");
        return collectionValues;
    }
}
