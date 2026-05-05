package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.u;

/* JADX INFO: renamed from: p2.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scrollable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lp2/i2;", "", "<init>", "()V", "Lp2/i1;", "a", "(Lz3/q;I)Lp2/i1;", "Ll6/u;", "layoutDirection", "Lp2/y1;", "orientation", "", "reverseScrolling", "b", "(Ll6/u;Lp2/y1;Z)Z", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2556i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2556i2 f59682a = new C2556i2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f59683b = 0;

    private C2556i2() {
    }

    public final InterfaceC2555i1 a(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1107739818, i11, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.flingBehavior (Scrollable.kt:591)");
        }
        InterfaceC2555i1 interfaceC2555i1B = C2619x2.b(interfaceC3901q, 0);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC2555i1B;
    }

    public final boolean b(u layoutDirection, EnumC2622y1 orientation, boolean reverseScrolling) {
        return (layoutDirection != u.Rtl || orientation == EnumC2622y1.Vertical) ? !reverseScrolling : reverseScrolling;
    }
}
