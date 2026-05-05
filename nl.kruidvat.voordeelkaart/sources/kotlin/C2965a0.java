package kotlin;

import b6.FontWeight;
import ce0.a;
import ce0.c;
import com.adjust.sdk.Constants;
import com.adyen.threeds2.R;
import h4.m;
import i6.j;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l30.j0;
import l6.x;
import s5.f;
import t2.t3;
import t2.x3;
import x5.TextStyle;
import z30.q;

/* JADX INFO: renamed from: tb0.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AddToCartMedicalProductSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2965a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2965a0 f71475a = new C2965a0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q<t3, InterfaceC3901q, Integer, j0> f71476b = m.c(544405064, false, new q() { // from class: tb0.z
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return C2965a0.c((t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(t3 KVButtonContainer, InterfaceC3901q interfaceC3901q, int i11) {
        s.i(KVButtonContainer, "$this$KVButtonContainer");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(544405064, i11, -1, "nl.kruidvat.customer.app.ui.common.ComposableSingletons$AddToCartMedicalProductSheetKt.lambda$544405064.<anonymous> (AddToCartMedicalProductSheet.kt:119)");
            }
            String strB = f.b(nl.kruidvat.voordeelkaart.R.string.pdp_medical_addtocart_moreinfo, interfaceC3901q, 6);
            long jG = x.g(21);
            long jG2 = x.g(24);
            C3423nc.o(strB, x3.h(o4.m.INSTANCE, 0.0f, 1, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new TextStyle(a.s(), jG, new FontWeight(Constants.MINIMAL_ERROR_STATUS_CODE), null, null, c.b(), null, 0L, null, null, null, 0L, null, null, null, j.INSTANCE.a(), 0, jG2, null, null, null, 0, 0, null, 16613336, null), interfaceC3901q, 48, 0, 131068);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final q<t3, InterfaceC3901q, Integer, j0> b() {
        return f71476b;
    }
}
