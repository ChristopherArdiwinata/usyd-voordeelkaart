package w70;

import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Caching.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a;\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u001e\u0010\u0004\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u00002,\u0010\u0004\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, d2 = {"T", "Lkotlin/Function1;", "Lg40/d;", "Ls70/b;", "factory", "Lw70/r2;", "a", "(Lz30/l;)Lw70/r2;", "Lkotlin/Function2;", "", "", "Lg40/p;", "Lw70/y1;", "b", "(Lz30/p;)Lw70/y1;", "", "Z", "useClassValue", "kotlinx-serialization-core"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f83366a;

    static {
        boolean z11;
        try {
            Class.forName("java.lang.ClassValue");
            z11 = true;
        } catch (Throwable unused) {
            z11 = false;
        }
        f83366a = z11;
    }

    public static final <T> r2<T> a(z30.l<? super g40.d<?>, ? extends s70.b<T>> factory) {
        kotlin.jvm.internal.s.i(factory, "factory");
        return f83366a ? new s(factory) : new x(factory);
    }

    public static final <T> y1<T> b(z30.p<? super g40.d<Object>, ? super List<? extends g40.p>, ? extends s70.b<T>> factory) {
        kotlin.jvm.internal.s.i(factory, "factory");
        return f83366a ? new t(factory) : new y(factory);
    }
}
