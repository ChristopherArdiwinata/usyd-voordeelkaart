package zb0;

import com.adyen.threeds2.R;
import kotlin.C3042h7;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.Tooltip;

/* JADX INFO: compiled from: DigitalSavingsFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f92516a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.r<t2.x, z30.l<? super Tooltip, l30.j0>, InterfaceC3901q, Integer, l30.j0> f92517b = h4.m.c(-2075241440, false, new z30.r() { // from class: zb0.a
        @Override // z30.r
        public final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
            return b.c((t2.x) obj, (z30.l) obj2, (InterfaceC3901q) obj3, ((Integer) obj4).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(t2.x KVScaffold, z30.l it, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(KVScaffold, "$this$KVScaffold");
        kotlin.jvm.internal.s.i(it, "it");
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.X(KVScaffold) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 131) != 130, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-2075241440, i11, -1, "nl.kruidvat.customer.app.ui.digital_saving.ComposableSingletons$DigitalSavingsFragmentKt.lambda$-2075241440.<anonymous> (DigitalSavingsFragment.kt:170)");
            }
            C3042h7.b(KVScaffold.j(o4.m.INSTANCE, o4.e.INSTANCE.e()), 0L, 0.0f, 0.0f, interfaceC3901q, 0, 14);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    public final z30.r<t2.x, z30.l<? super Tooltip, l30.j0>, InterfaceC3901q, Integer, l30.j0> b() {
        return f92517b;
    }
}
