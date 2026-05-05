package t2;

import com.adyen.threeds2.R;
import kotlin.C2429o2;
import kotlin.InterfaceC2464y0;
import kotlin.Metadata;
import o4.e;

/* JADX INFO: compiled from: Column.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0017¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lt2/j0;", "Lt2/i0;", "<init>", "()V", "Lo4/m;", "", "weight", "", "fill", "a", "(Lo4/m;FZ)Lo4/m;", "Lo4/e$b;", "alignment", "c", "(Lo4/m;Lo4/e$b;)Lo4/m;", "Ll5/o2;", "alignmentLine", "d", "(Lo4/m;Ll5/o2;)Lo4/m;", "Lkotlin/Function1;", "Ll5/y0;", "", "alignmentLineBlock", "b", "(Lo4/m;Lz30/l;)Lo4/m;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j0 f70646a = new j0();

    private j0() {
    }

    @Override // t2.i0
    public o4.m a(o4.m mVar, float f11, boolean z11) {
        if (!(((double) f11) > 0.0d)) {
            u2.a.a("invalid weight; must be greater than zero");
        }
        return mVar.x(new m2(f40.k.i(f11, Float.MAX_VALUE), z11));
    }

    @Override // t2.i0
    public o4.m b(o4.m mVar, z30.l<? super InterfaceC2464y0, Integer> lVar) {
        return mVar.x(new a5(lVar));
    }

    @Override // t2.i0
    public o4.m c(o4.m mVar, e.b bVar) {
        return mVar.x(new r1(bVar));
    }

    @Override // t2.i0
    public o4.m d(o4.m mVar, C2429o2 c2429o2) {
        return mVar.x(new b5(c2429o2));
    }
}
