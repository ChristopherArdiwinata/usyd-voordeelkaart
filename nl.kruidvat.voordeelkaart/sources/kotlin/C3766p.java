package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3702v;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: renamed from: y2.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PagerBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ly2/h1;", "state", "", "beyondViewportPageCount", "Lx2/v;", "a", "(Ly2/h1;ILz3/q;I)Lx2/v;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3766p {
    public static final InterfaceC3702v a(AbstractC3745h1 abstractC3745h1, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        if (C3804c0.m()) {
            C3804c0.q(373558254, i12, -1, "androidx.compose.foundation.pager.rememberPagerBeyondBoundsState (PagerBeyondBoundsModifier.kt:25)");
        }
        boolean z11 = ((((i12 & 14) ^ 6) > 4 && interfaceC3901q.X(abstractC3745h1)) || (i12 & 6) == 4) | ((((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.d(i11)) || (i12 & 48) == 32);
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new C3768q(abstractC3745h1, i11);
            interfaceC3901q.w(objE);
        }
        C3768q c3768q = (C3768q) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c3768q;
    }
}
