package i70;

import com.adyen.threeds2.R;
import kotlin.C2362r;
import kotlin.Metadata;

/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"T", "value", "Li70/b0;", "a", "(Ljava/lang/Object;)Li70/b0;", "Li70/p0;", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "Li70/g;", "d", "(Li70/p0;Lp30/h;ILh70/a;)Li70/g;", "Lk70/e0;", "Lk70/e0;", "NONE", "b", "PENDING", "kotlinx-coroutines-core"}, k = 2, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k70.e0 f36958a = new k70.e0("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k70.e0 f36959b = new k70.e0("PENDING");

    public static final <T> b0<T> a(T t11) {
        if (t11 == null) {
            t11 = (T) C2362r.f41547a;
        }
        return new q0(t11);
    }

    public static final <T> g<T> d(p0<? extends T> p0Var, p30.h hVar, int i11, h70.a aVar) {
        return (((i11 < 0 || i11 >= 2) && i11 != -2) || aVar != h70.a.DROP_OLDEST) ? h0.e(p0Var, hVar, i11, aVar) : p0Var;
    }
}
