package nd0;

import b6.FontWeight;
import com.adyen.threeds2.R;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import t2.t3;

/* JADX INFO: compiled from: ProductListMedicalWarningBottomSheet.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f52361a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static z30.q<t3, InterfaceC3901q, Integer, j0> f52362b = h4.m.c(674689402, false, new z30.q() { // from class: nd0.a
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.e((t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static z30.q<t3, InterfaceC3901q, Integer, j0> f52363c = h4.m.c(-171641181, false, new z30.q() { // from class: nd0.b
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return c.f((t3) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 e(t3 Button, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(Button, "$this$Button");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(674689402, i11, -1, "nl.kruidvat.customer.app.ui.plp.utils.ComposableSingletons$ProductListMedicalWarningBottomSheetKt.lambda$674689402.<anonymous> (ProductListMedicalWarningBottomSheet.kt:122)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_detail_medical_warning_yes, interfaceC3901q, 6);
            b6.m mVarA = ce0.c.a();
            C3423nc.o(strB, null, ce0.a.u0(), null, l6.x.g(16), null, FontWeight.INSTANCE.b(), mVarA, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 0, 261930);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 f(t3 Button, InterfaceC3901q interfaceC3901q, int i11) {
        kotlin.jvm.internal.s.i(Button, "$this$Button");
        if (interfaceC3901q.q((i11 & 17) != 16, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-171641181, i11, -1, "nl.kruidvat.customer.app.ui.plp.utils.ComposableSingletons$ProductListMedicalWarningBottomSheetKt.lambda$-171641181.<anonymous> (ProductListMedicalWarningBottomSheet.kt:151)");
            }
            String strB = s5.f.b(nl.kruidvat.voordeelkaart.R.string.product_detail_medical_warning_no, interfaceC3901q, 6);
            b6.m mVarA = ce0.c.a();
            C3423nc.o(strB, null, ce0.a.u0(), null, l6.x.g(16), null, FontWeight.INSTANCE.b(), mVarA, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC3901q, 14180736, 0, 261930);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final z30.q<t3, InterfaceC3901q, Integer, j0> c() {
        return f52363c;
    }

    public final z30.q<t3, InterfaceC3901q, Integer, j0> d() {
        return f52362b;
    }
}
