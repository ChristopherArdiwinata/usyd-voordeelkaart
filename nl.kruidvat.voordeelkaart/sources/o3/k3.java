package o3;

import com.adyen.threeds2.R;
import kotlin.AbstractC3870l3;
import kotlin.C3881n0;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextSelectionColors.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\"\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u001a\u0010\u000e\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u0012\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lz3/l3;", "Lo3/i3;", "a", "Lz3/l3;", "c", "()Lz3/l3;", "LocalTextSelectionColors", "Lv4/r1;", "b", "J", "DefaultSelectionColor", "Lo3/i3;", "getDefaultTextSelectionColors$annotations", "()V", "DefaultTextSelectionColors", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class k3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC3870l3<SelectionColors> f55850a = C3881n0.h(null, new z30.a() { // from class: o3.j3
        @Override // z30.a
        public final Object invoke() {
            return k3.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f55851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SelectionColors f55852c;

    static {
        long jD = v4.t1.d(4282550004L);
        f55851b = jD;
        f55852c = new SelectionColors(jD, v4.r1.n(jD, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectionColors b() {
        return f55852c;
    }

    public static final AbstractC3870l3<SelectionColors> c() {
        return f55850a;
    }
}
