package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.EnumC2622y1;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import o4.m;
import z30.a;

/* JADX INFO: renamed from: x2.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LazyLayoutSemantics.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u001aA\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lo4/m;", "Lkotlin/Function0;", "Lx2/n0;", "itemProviderLambda", "Lx2/s1;", "state", "Lp2/y1;", "orientation", "", "userScrollEnabled", "reverseScrolling", "c", "(Lo4/m;Lz30/a;Lx2/s1;Lp2/y1;ZZLz3/q;I)Lo4/m;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "", "b", "(II)F", "canScrollForward", "a", "(IIZ)F", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3696t1 {
    public static final float a(int i11, int i12, boolean z11) {
        return z11 ? b(i11, i12) + 100 : b(i11, i12);
    }

    public static final float b(int i11, int i12) {
        return i12 + (i11 * 500);
    }

    public static final m c(m mVar, a<? extends InterfaceC3671n0> aVar, InterfaceC3692s1 interfaceC3692s1, EnumC2622y1 enumC2622y1, boolean z11, boolean z12, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(1070136913, i11, -1, "androidx.compose.foundation.lazy.layout.lazyLayoutSemantics (LazyLayoutSemantics.kt:48)");
        }
        m mVarX = mVar.x(new C3700u1(aVar, interfaceC3692s1, enumC2622y1, z11, z12));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return mVarX;
    }
}
