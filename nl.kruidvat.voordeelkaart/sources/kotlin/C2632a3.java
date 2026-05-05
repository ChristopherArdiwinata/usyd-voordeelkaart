package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import u3.RippleAlpha;
import v4.r1;
import v4.t1;

/* JADX INFO: renamed from: p3.a3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Ripple.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lp3/a3;", "", "<init>", "()V", "Lv4/r1;", "contentColor", "", "lightTheme", "b", "(JZ)J", "Lu3/c;", "a", "(JZ)Lu3/c;", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2632a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2632a3 f60143a = new C2632a3();

    private C2632a3() {
    }

    public final RippleAlpha a(long contentColor, boolean lightTheme) {
        return lightTheme ? ((double) t1.i(contentColor)) > 0.5d ? C2646c3.f60208d : C2646c3.f60209e : C2646c3.f60210f;
    }

    public final long b(long contentColor, boolean lightTheme) {
        return (lightTheme || ((double) t1.i(contentColor)) >= 0.5d) ? contentColor : r1.INSTANCE.i();
    }
}
