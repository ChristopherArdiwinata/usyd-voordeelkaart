package w3;

import com.adyen.threeds2.R;
import kotlin.C3412n1;
import kotlin.C3423nc;
import kotlin.C3804c0;
import kotlin.C3877m3;
import kotlin.C3881n0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import x5.TextStyle;

/* JADX INFO: compiled from: ProvideContentColorTextStyle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lv4/r1;", "contentColor", "Lx5/b4;", "textStyle", "Lkotlin/Function0;", "Ll30/j0;", "content", "b", "(JLx5/b4;Lz30/p;Lz3/q;I)V", "material3"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a2 {
    public static final void b(final long j11, final TextStyle textStyle, final z30.p<? super InterfaceC3901q, ? super Integer, l30.j0> pVar, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(-684938728);
        if ((i11 & 6) == 0) {
            i12 = (interfaceC3901qJ.e(j11) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= interfaceC3901qJ.X(textStyle) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(pVar) ? 256 : 128;
        }
        if (interfaceC3901qJ.q((i12 & 147) != 146, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(-684938728, i12, -1, "androidx.compose.material3.internal.ProvideContentColorTextStyle (ProvideContentColorTextStyle.kt:38)");
            }
            C3881n0.d(new C3877m3[]{C3412n1.a().d(v4.r1.j(j11)), C3423nc.y().d(((TextStyle) interfaceC3901qJ.Q(C3423nc.y())).J(textStyle))}, pVar, interfaceC3901qJ, ((i12 >> 3) & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) | C3877m3.f91614i);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901qJ.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901qJ.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: w3.z1
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return a2.c(j11, textStyle, pVar, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 c(long j11, TextStyle textStyle, z30.p pVar, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        b(j11, textStyle, pVar, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }
}
