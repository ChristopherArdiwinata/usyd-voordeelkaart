package w70;

import com.adyen.threeds2.R;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR,\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR*\u0010\u0013\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lw70/x;", "T", "Lw70/r2;", "Lkotlin/Function1;", "Lg40/d;", "Ls70/b;", "compute", "<init>", "(Lz30/l;)V", "", "key", "a", "(Lg40/d;)Ls70/b;", "Lz30/l;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lw70/m;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "kotlinx-serialization-core"}, k = 1, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class x<T> implements r2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final z30.l<g40.d<?>, s70.b<T>> compute;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ConcurrentHashMap<Class<?>, m<T>> cache;

    /* JADX WARN: Multi-variable type inference failed */
    public x(z30.l<? super g40.d<?>, ? extends s70.b<T>> compute) {
        kotlin.jvm.internal.s.i(compute, "compute");
        this.compute = compute;
        this.cache = new ConcurrentHashMap<>();
    }

    @Override // w70.r2
    public s70.b<T> a(g40.d<Object> key) {
        m<T> mVarPutIfAbsent;
        kotlin.jvm.internal.s.i(key, "key");
        ConcurrentHashMap<Class<?>, m<T>> concurrentHashMap = this.cache;
        Class<?> clsB = y30.a.b(key);
        m<T> mVar = concurrentHashMap.get(clsB);
        if (mVar == null && (mVarPutIfAbsent = concurrentHashMap.putIfAbsent(clsB, (mVar = new m<>(this.compute.invoke(key))))) != null) {
            mVar = mVarPutIfAbsent;
        }
        return mVar.serializer;
    }
}
