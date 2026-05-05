package y70;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l30.u;

/* JADX INFO: compiled from: ArrayPools.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002¨\u0006\u0004"}, d2 = {"", "a", "I", "MAX_CHARS_IN_POOL", "kotlinx-serialization-json"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f90124a;

    static {
        Object objB;
        try {
            u.Companion companion = l30.u.INSTANCE;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            objB = l30.u.b(property != null ? x60.r.v(property) : null);
        } catch (Throwable th2) {
            u.Companion companion2 = l30.u.INSTANCE;
            objB = l30.u.b(l30.v.a(th2));
        }
        Integer num = (Integer) (l30.u.g(objB) ? null : objB);
        f90124a = num != null ? num.intValue() : 2097152;
    }
}
