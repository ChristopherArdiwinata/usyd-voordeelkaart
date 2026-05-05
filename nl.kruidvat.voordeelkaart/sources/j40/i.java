package j40;

import com.adyen.threeds2.R;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: caches.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u0010\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u0012\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011\"*\u0010\u0017\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u0014*\u0004\u0018\u00010\u00000\u00000\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016\"<\u0010#\u001a*\u0012&\u0012$\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\r0 j\u0002`!\u0012\u0004\u0012\u00020\u000f0\u001f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0016*0\b\u0002\u0010$\"\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\r0 2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\r0 ¨\u0006%"}, d2 = {"", "T", "Ljava/lang/Class;", "jClass", "Lj40/f0;", "m", "(Ljava/lang/Class;)Lj40/f0;", "Lg40/f;", "n", "(Ljava/lang/Class;)Lg40/f;", "", "Lg40/r;", "arguments", "", "isMarkedNullable", "Lg40/p;", "k", "(Ljava/lang/Class;Ljava/util/List;Z)Lg40/p;", "l", "Lj40/b;", "kotlin.jvm.PlatformType", "a", "Lj40/b;", "K_CLASS_CACHE", "Lj40/b2;", "b", "K_PACKAGE_CACHE", "c", "CACHE_FOR_BASE_CLASSIFIERS", "d", "CACHE_FOR_NULLABLE_BASE_CLASSIFIERS", "Ljava/util/concurrent/ConcurrentHashMap;", "Ll30/s;", "Lkotlin/reflect/jvm/internal/Key;", "e", "CACHE_FOR_GENERIC_CLASSIFIERS", "Key", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b<f0<? extends Object>> f41253a = c.a(d.f41176a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b<b2> f41254b = c.a(e.f41187a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b<g40.p> f41255c = c.a(f.f41199a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b<g40.p> f41256d = c.a(g.f41230a);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b<ConcurrentHashMap<l30.s<List<g40.r>, Boolean>, g40.p>> f41257e = c.a(h.f41246a);

    /* JADX INFO: Access modifiers changed from: private */
    public static final g40.p a(Class it) {
        kotlin.jvm.internal.s.i(it, "it");
        return h40.c.b(m(it), kotlin.collections.u.n(), false, kotlin.collections.u.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConcurrentHashMap b(Class it) {
        kotlin.jvm.internal.s.i(it, "it");
        return new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g40.p c(Class it) {
        kotlin.jvm.internal.s.i(it, "it");
        return h40.c.b(m(it), kotlin.collections.u.n(), true, kotlin.collections.u.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f0 d(Class it) {
        kotlin.jvm.internal.s.i(it, "it");
        return new f0(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 e(Class it) {
        kotlin.jvm.internal.s.i(it, "it");
        return new b2(it);
    }

    public static final <T> g40.p k(Class<T> jClass, List<g40.r> arguments, boolean z11) {
        kotlin.jvm.internal.s.i(jClass, "jClass");
        kotlin.jvm.internal.s.i(arguments, "arguments");
        return arguments.isEmpty() ? z11 ? f41256d.a(jClass) : f41255c.a(jClass) : l(jClass, arguments, z11);
    }

    private static final <T> g40.p l(Class<T> cls, List<g40.r> list, boolean z11) {
        ConcurrentHashMap<l30.s<List<g40.r>, Boolean>, g40.p> concurrentHashMapA = f41257e.a(cls);
        l30.s<List<g40.r>, Boolean> sVarA = l30.z.a(list, Boolean.valueOf(z11));
        g40.p pVar = concurrentHashMapA.get(sVarA);
        if (pVar == null) {
            g40.p pVarB = h40.c.b(m(cls), list, z11, kotlin.collections.u.n());
            g40.p pVarPutIfAbsent = concurrentHashMapA.putIfAbsent(sVarA, pVarB);
            pVar = pVarPutIfAbsent == null ? pVarB : pVarPutIfAbsent;
        }
        kotlin.jvm.internal.s.h(pVar, "getOrPut(...)");
        return pVar;
    }

    public static final <T> f0<T> m(Class<T> jClass) {
        kotlin.jvm.internal.s.i(jClass, "jClass");
        b1 b1VarA = f41253a.a(jClass);
        kotlin.jvm.internal.s.g(b1VarA, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (f0) b1VarA;
    }

    public static final <T> g40.f n(Class<T> jClass) {
        kotlin.jvm.internal.s.i(jClass, "jClass");
        return f41254b.a(jClass);
    }
}
