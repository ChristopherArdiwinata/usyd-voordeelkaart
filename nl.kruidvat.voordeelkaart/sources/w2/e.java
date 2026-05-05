package w2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3702v;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: LazyGridBeyondBoundsModifier.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lw2/i1;", "state", "Lx2/v;", "a", "(Lw2/i1;Lz3/q;I)Lx2/v;", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e {
    public static final InterfaceC3702v a(i1 i1Var, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(2004349821, i11, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridBeyondBoundsState (LazyGridBeyondBoundsModifier.kt:24)");
        }
        boolean z11 = (((i11 & 14) ^ 6) > 4 && interfaceC3901q.X(i1Var)) || (i11 & 6) == 4;
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            objE = new f(i1Var);
            interfaceC3901q.w(objE);
        }
        f fVar = (f) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return fVar;
    }
}
