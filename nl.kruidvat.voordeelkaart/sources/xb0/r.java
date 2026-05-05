package xb0;

import com.adyen.threeds2.R;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: SignupPersonalDataScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r f86767a = new r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, l30.j0> f86768b = h4.m.c(1602069121, false, new z30.p() { // from class: xb0.q
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return r.c((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1602069121, i11, -1, "nl.kruidvat.customer.app.ui.credentials.registration.steps.ComposableSingletons$SignupPersonalDataScreenKt.lambda$1602069121.<anonymous> (SignupPersonalDataScreen.kt:194)");
            }
            C3423nc.o(s5.f.b(nl.kruidvat.voordeelkaart.R.string.registration_personaldata_age_alert_message, interfaceC3901q, 6), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 0, 0, 262142);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.p<InterfaceC3901q, Integer, l30.j0> b() {
        return f86768b;
    }
}
