package j40;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.u;

/* JADX INFO: compiled from: CacheByClass.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "V", "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "Lj40/b;", "a", "(Lz30/l;)Lj40/b;", "kotlin-reflection"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {
    static {
        Object objB;
        try {
            u.Companion companion = l30.u.INSTANCE;
            objB = l30.u.b(Class.forName("java.lang.ClassValue"));
        } catch (Throwable th2) {
            u.Companion companion2 = l30.u.INSTANCE;
            objB = l30.u.b(l30.v.a(th2));
        }
        if (l30.u.h(objB)) {
            objB = Boolean.TRUE;
        }
        Object objB2 = l30.u.b(objB);
        Boolean bool = Boolean.FALSE;
        if (l30.u.g(objB2)) {
            objB2 = bool;
        }
        ((Boolean) objB2).getClass();
    }

    public static final <V> b<V> a(z30.l<? super Class<?>, ? extends V> compute) {
        kotlin.jvm.internal.s.i(compute, "compute");
        return new j(compute);
    }
}
