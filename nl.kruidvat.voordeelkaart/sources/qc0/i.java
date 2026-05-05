package qc0;

import com.adyen.threeds2.R;
import kotlin.C3246c0;
import kotlin.C3364jd;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import n2.k1;

/* JADX INFO: compiled from: RegularSeasonMaintenanceScreen.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f62715a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, j0> f62716b = h4.m.c(-614554573, false, new z30.p() { // from class: qc0.g
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return i.e((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.p<InterfaceC3901q, Integer, j0> f62717c = h4.m.c(1376060046, false, new z30.p() { // from class: qc0.h
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return i.d((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 d(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1376060046, i11, -1, "nl.kruidvat.customer.app.ui.maintenance.ComposableSingletons$RegularSeasonMaintenanceScreenKt.lambda$1376060046.<anonymous> (RegularSeasonMaintenanceScreen.kt:54)");
            }
            C3246c0.o(f62716b, null, null, null, 0.0f, null, C3364jd.f78397a.g(ce0.a.Q(), 0L, 0L, 0L, 0L, interfaceC3901q, (C3364jd.f78407k << 15) | 6, 30), null, interfaceC3901q, 6, 190);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-614554573, i11, -1, "nl.kruidvat.customer.app.ui.maintenance.ComposableSingletons$RegularSeasonMaintenanceScreenKt.lambda$-614554573.<anonymous> (RegularSeasonMaintenanceScreen.kt:59)");
            }
            k1.c(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.logo_kruidvat_outlined, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_kv_logo, interfaceC3901q, 6), null, null, null, 0.0f, null, interfaceC3901q, z4.c.f91912g, R.styleable.AppCompatTheme_windowMinWidthMajor);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final z30.p<InterfaceC3901q, Integer, j0> c() {
        return f62717c;
    }
}
