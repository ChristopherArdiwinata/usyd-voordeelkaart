package zb0;

import com.adyen.threeds2.R;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import t2.e3;
import t2.x3;

/* JADX INFO: compiled from: DigitalSavingsHeader.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f92561a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<o4.m, InterfaceC3901q, Integer, l30.j0> f92562b = h4.m.c(-2128518910, false, new z30.q() { // from class: zb0.c
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return e.f((o4.m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<z30.a<l30.j0>, InterfaceC3901q, Integer, l30.j0> f92563c = h4.m.c(1358927928, false, new z30.q() { // from class: zb0.d
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return e.e((z30.a) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 e(z30.a onClose, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(onClose, "onClose");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.G(onClose) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1358927928, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.ComposableSingletons$DigitalSavingsHeaderKt.lambda$1358927928.<anonymous> (DigitalSavingsHeader.kt:276)");
            }
            gb0.e0.c(o4.m.INSTANCE, null, s5.f.b(nl.kruidvat.voordeelkaart.R.string.digital_savings_stamps_popover_text, interfaceC3901q, 6), onClose, interfaceC3901q, ((i11 << 9) & 7168) | 6, 2);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 f(o4.m modifier, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(modifier, "modifier");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(modifier) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2128518910, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.ComposableSingletons$DigitalSavingsHeaderKt.lambda$-2128518910.<anonymous> (DigitalSavingsHeader.kt:266)");
            }
            C3559x2.e(s5.d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_info, interfaceC3901q, 6), null, x3.r(e3.p(modifier, l6.i.j(5), 0.0f, 2, null), l6.i.j(14)), ce0.a.D(), interfaceC3901q, z4.c.f91912g | 3120, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.q<o4.m, InterfaceC3901q, Integer, l30.j0> c() {
        return f92562b;
    }

    public final z30.q<z30.a<l30.j0>, InterfaceC3901q, Integer, l30.j0> d() {
        return f92563c;
    }
}
