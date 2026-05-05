package w3;

import com.adyen.threeds2.R;
import i2.g2;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x2 implements z30.q<g2.b<n1>, InterfaceC3901q, Integer, i2.h0<Float>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i2.h0<Float> f82812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ i2.h0<Float> f82813b;

    public x2(i2.h0<Float> h0Var, i2.h0<Float> h0Var2) {
        this.f82812a = h0Var;
        this.f82813b = h0Var2;
    }

    public final i2.h0<Float> a(g2.b<n1> bVar, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-984009111);
        if (C3804c0.m()) {
            C3804c0.q(-984009111, i11, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:404)");
        }
        n1 n1Var = n1.Focused;
        n1 n1Var2 = n1.UnfocusedEmpty;
        i2.h0<Float> h0Var = bVar.g(n1Var, n1Var2) ? this.f82812a : (bVar.g(n1Var2, n1Var) || bVar.g(n1.UnfocusedNotEmpty, n1Var2)) ? this.f82813b : this.f82812a;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return h0Var;
    }

    @Override // z30.q
    public /* bridge */ /* synthetic */ i2.h0<Float> invoke(g2.b<n1> bVar, InterfaceC3901q interfaceC3901q, Integer num) {
        return a(bVar, interfaceC3901q, num.intValue());
    }
}
