package kotlin;

import com.adyen.threeds2.R;
import h4.m;
import kotlin.C3559x2;
import kotlin.C3804c0;
import kotlin.InterfaceC2223m;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import s5.d;
import v4.r1;
import z30.q;
import z4.c;

/* JADX INFO: renamed from: tb0.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KVEntrySelectorComposable.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3035h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3035h0 f71952a = new C3035h0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q<InterfaceC2223m, InterfaceC3901q, Integer, j0> f71953b = m.c(689001213, false, new q() { // from class: tb0.g0
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return C3035h0.c((InterfaceC2223m) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(InterfaceC2223m AnimatedVisibility, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3804c0.m()) {
            C3804c0.q(689001213, i11, -1, "nl.kruidvat.customer.app.ui.common.ComposableSingletons$KVEntrySelectorComposableKt.lambda$689001213.<anonymous> (KVEntrySelectorComposable.kt:57)");
        }
        C3559x2.e(d.c(nl.kruidvat.voordeelkaart.R.drawable.ic_selected_entry, interfaceC3901q, 6), "Checked", null, r1.INSTANCE.h(), interfaceC3901q, c.f91912g | 3120, 4);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return j0.f45804a;
    }

    public final q<InterfaceC2223m, InterfaceC3901q, Integer, j0> b() {
        return f71953b;
    }
}
