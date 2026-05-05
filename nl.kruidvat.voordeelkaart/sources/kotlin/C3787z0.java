package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3692s1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: renamed from: y2.z0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ly2/h1;", "state", "", "isVertical", "Lx2/s1;", "a", "(Ly2/h1;ZLz3/q;I)Lx2/s1;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3787z0 {
    public static final InterfaceC3692s1 a(AbstractC3745h1 abstractC3745h1, boolean z11, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-786344289, i11, -1, "androidx.compose.foundation.pager.rememberPagerSemanticState (PagerSemantics.kt:26)");
        }
        boolean z12 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(abstractC3745h1)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.b(z11)) || (i11 & 48) == 32);
        Object objE = interfaceC3901q.E();
        if (z12 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = C3755l.a(abstractC3745h1, z11);
            interfaceC3901q.w(objE);
        }
        InterfaceC3692s1 interfaceC3692s1 = (InterfaceC3692s1) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return interfaceC3692s1;
    }
}
