package k3;

import com.adyen.threeds2.R;
import h5.v;
import kotlin.Metadata;
import kotlin.r6;
import l30.j0;
import l6.i;
import n5.DpTouchBoundsExpansion;
import n5.g2;
import o4.m;

/* JADX INFO: compiled from: StylusHandwriting.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a1\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\"\u001a\u0010\u000e\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u001a\u0010\u0010\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u000f\u0010\r\"\u001a\u0010\u0015\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\n\u0010\u0014¨\u0006\u0016"}, d2 = {"Lo4/m;", "", "enabled", "showHoverIcon", "Lkotlin/Function0;", "Ll30/j0;", "onHandwritingSlopExceeded", "b", "(Lo4/m;ZZLz30/a;)Lo4/m;", "Ll6/i;", "a", "F", "getHandwritingBoundsVerticalOffset", "()F", "HandwritingBoundsVerticalOffset", "getHandwritingBoundsHorizontalOffset", "HandwritingBoundsHorizontalOffset", "Ln5/s;", "c", "Ln5/s;", "()Ln5/s;", "HandwritingBoundsExpansion", "foundation"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f43030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f43031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final DpTouchBoundsExpansion f43032c;

    static {
        float fJ = i.j(40);
        f43030a = fJ;
        float fJ2 = i.j(10);
        f43031b = fJ2;
        f43032c = g2.a(fJ2, fJ, fJ2, fJ);
    }

    public static final DpTouchBoundsExpansion a() {
        return f43032c;
    }

    public static final m b(m mVar, boolean z11, boolean z12, z30.a<j0> aVar) {
        if (!z11 || !d.a()) {
            return mVar;
        }
        if (z12) {
            mVar = v.c(mVar, r6.a(), false, f43032c);
        }
        return mVar.x(new a(aVar));
    }
}
