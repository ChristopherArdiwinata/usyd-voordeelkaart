package ac0;

import com.adyen.threeds2.R;
import h4.m;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.p;

/* JADX INFO: compiled from: DigitalSavingsAboutDialog.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f1551a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p<InterfaceC3901q, Integer, j0> f1552b = m.c(1568113036, false, new p() { // from class: ac0.a
        @Override // z30.p
        public final Object invoke(Object obj, Object obj2) {
            return b.c((InterfaceC3901q) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1568113036, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.about.ComposableSingletons$DigitalSavingsAboutDialogKt.lambda$1568113036.<anonymous> (DigitalSavingsAboutDialog.kt:89)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_close_icon, interfaceC3901q, 6), s5.f.b(nl.kruidvat.voordeelkaart.R.string.accessibility_navbar_icon_close, interfaceC3901q, 6), null, 0L, interfaceC3901q, z4.c.f91912g, 12);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final p<InterfaceC3901q, Integer, j0> b() {
        return f1552b;
    }
}
