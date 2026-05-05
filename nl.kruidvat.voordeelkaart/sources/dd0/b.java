package dd0;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import z30.r;

/* JADX INFO: compiled from: WelcomeScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f23949a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static r<OnBoardingPage, Integer, InterfaceC3901q, Integer, j0> f23950b = h4.m.c(-1890100966, false, new r() { // from class: dd0.a
        @Override // z30.r
        public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
            return b.c((OnBoardingPage) obj, ((Integer) obj2).intValue(), (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(OnBoardingPage page, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        int i13;
        s.i(page, "page");
        if ((i12 & 6) == 0) {
            i13 = (interfaceC3901q.X(page) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= interfaceC3901q.d(i11) ? 32 : 16;
        }
        if (interfaceC3901q.q((i13 & 147) != 146, i13 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-1890100966, i13, -1, "nl.kruidvat.customer.app.ui.onboarding.ComposableSingletons$WelcomeScreenKt.lambda$-1890100966.<anonymous> (WelcomeScreen.kt:82)");
            }
            e.b(page, i11, null, interfaceC3901q, i13 & R.styleable.AppCompatTheme_windowNoTitle, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final r<OnBoardingPage, Integer, InterfaceC3901q, Integer, j0> b() {
        return f23950b;
    }
}
