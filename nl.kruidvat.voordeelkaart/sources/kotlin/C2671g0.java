package kotlin;

import com.adyen.threeds2.R;
import h4.m;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.q;

/* JADX INFO: renamed from: p3.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SnackbarHost.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2671g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2671g0 f60310a = new C2671g0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q<InterfaceC2787x3, InterfaceC3901q, Integer, j0> f60311b = m.c(1890101041, false, new q() { // from class: p3.f0
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return C2671g0.c((InterfaceC2787x3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(InterfaceC2787x3 interfaceC2787x3, InterfaceC3901q interfaceC3901q, int i11) {
        int i12;
        if ((i11 & 6) == 0) {
            i12 = i11 | ((i11 & 8) == 0 ? interfaceC3901q.X(interfaceC2787x3) : interfaceC3901q.G(interfaceC2787x3) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if (interfaceC3901q.q((i12 & 19) != 18, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1890101041, i12, -1, "androidx.compose.material.ComposableSingletons$SnackbarHostKt.lambda$1890101041.<anonymous> (SnackbarHost.kt:154)");
            }
            C2794y4.r(interfaceC2787x3, null, false, null, 0L, 0L, 0L, 0.0f, interfaceC3901q, i12 & 14, 254);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final q<InterfaceC2787x3, InterfaceC3901q, Integer, j0> b() {
        return f60311b;
    }
}
