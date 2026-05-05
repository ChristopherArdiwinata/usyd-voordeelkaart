package v2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3702v;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyListBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lv2/z0;", "state", "", "beyondBoundsItemCount", "Lx2/v;", "a", "(Lv2/z0;ILz3/q;I)Lx2/v;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j {
    public static final InterfaceC3702v a(z0 z0Var, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        if (C3804c0.m()) {
            C3804c0.q(-1877443446, i12, -1, "androidx.compose.foundation.lazy.rememberLazyListBeyondBoundsState (LazyListBeyondBoundsModifier.kt:27)");
        }
        boolean z11 = ((((i12 & 14) ^ 6) > 4 && interfaceC3901q.X(z0Var)) || (i12 & 6) == 4) | ((((i12 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.d(i11)) || (i12 & 48) == 32);
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new k(z0Var, i11);
            interfaceC3901q.w(objE);
        }
        k kVar = (k) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return kVar;
    }
}
