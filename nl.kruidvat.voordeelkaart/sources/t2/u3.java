package t2;

import com.adyen.threeds2.R;
import kotlin.C2374b;
import kotlin.C2434q;
import kotlin.InterfaceC2464y0;
import kotlin.Metadata;
import o4.e;

/* JADX INFO: compiled from: Row.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0017¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u0004*\u00020\u0004H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0019\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lt2/u3;", "Lt2/t3;", "<init>", "()V", "Lo4/m;", "", "weight", "", "fill", "a", "(Lo4/m;FZ)Lo4/m;", "Lo4/e$c;", "alignment", "c", "(Lo4/m;Lo4/e$c;)Lo4/m;", "Ll5/q;", "alignmentLine", "f", "(Lo4/m;Ll5/q;)Lo4/m;", "d", "(Lo4/m;)Lo4/m;", "Lkotlin/Function1;", "Ll5/y0;", "", "alignmentLineBlock", "b", "(Lo4/m;Lz30/l;)Lo4/m;", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u3 implements t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3 f70811a = new u3();

    private u3() {
    }

    @Override // t2.t3
    public o4.m a(o4.m mVar, float f11, boolean z11) {
        if (!(((double) f11) > 0.0d)) {
            u2.a.a("invalid weight; must be greater than zero");
        }
        return mVar.x(new m2(f40.k.i(f11, Float.MAX_VALUE), z11));
    }

    @Override // t2.t3
    public o4.m b(o4.m mVar, z30.l<? super InterfaceC2464y0, Integer> lVar) {
        return mVar.x(new a5(lVar));
    }

    @Override // t2.t3
    public o4.m c(o4.m mVar, e.c cVar) {
        return mVar.x(new m4(cVar));
    }

    @Override // t2.t3
    public o4.m d(o4.m mVar) {
        return f(mVar, C2374b.a());
    }

    @Override // t2.t3
    public o4.m f(o4.m mVar, C2434q c2434q) {
        return mVar.x(new b5(c2434q));
    }
}
