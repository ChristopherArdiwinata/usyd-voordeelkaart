package kotlin;

import com.adyen.threeds2.R;
import i2.a0;
import kotlin.C2225m1;
import kotlin.C2231o1;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: renamed from: p2.x2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scrollable.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lp2/h2;", "a", "()Lp2/h2;", "Lp2/i1;", "b", "(Lz3/q;I)Lp2/i1;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2619x2 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC2551h2 a() {
        return new C2544g0(C2225m1.c(C2571l2.i()), null, 2, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC2555i1 b(InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(162564459, i11, -1, "androidx.compose.foundation.gestures.rememberPlatformDefaultFlingBehavior (Scrollable.android.kt:28)");
        }
        a0 a0VarB = C2231o1.b(interfaceC3901q, 0);
        boolean zX = interfaceC3901q.X(a0VarB);
        Object objE = interfaceC3901q.E();
        if (zX || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C2544g0(a0VarB, null, 2, 0 == true ? 1 : 0);
            interfaceC3901q.w(objE);
        }
        C2544g0 c2544g0 = (C2544g0) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c2544g0;
    }
}
