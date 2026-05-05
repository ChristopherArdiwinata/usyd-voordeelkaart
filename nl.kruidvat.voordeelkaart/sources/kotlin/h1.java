package kotlin;

import com.adyen.threeds2.R;
import h4.m;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l30.j0;
import z30.p;
import z30.q;

/* JADX INFO: compiled from: CoreTextField.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h1 f11696a = new h1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static q<p<? super InterfaceC3901q, ? super Integer, j0>, InterfaceC3901q, Integer, j0> f11697b = m.c(559628295, false, new q() { // from class: c3.g1
        @Override // z30.q
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return h1.c((p) obj, (InterfaceC3901q) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final j0 c(p pVar, InterfaceC3901q interfaceC3901q, int i11) {
        if ((i11 & 6) == 0) {
            i11 |= interfaceC3901q.G(pVar) ? 4 : 2;
        }
        if (interfaceC3901q.q((i11 & 19) != 18, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(559628295, i11, -1, "androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt.lambda$559628295.<anonymous> (CoreTextField.kt:210)");
            }
            pVar.invoke(interfaceC3901q, Integer.valueOf(i11 & 14));
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return j0.f45804a;
    }

    public final q<p<? super InterfaceC3901q, ? super Integer, j0>, InterfaceC3901q, Integer, j0> b() {
        return f11697b;
    }
}
