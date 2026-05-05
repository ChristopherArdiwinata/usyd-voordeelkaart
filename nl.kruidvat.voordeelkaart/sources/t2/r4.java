package t2;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\u000e\u001a\u00020\t*\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018\u001a5\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00192\b\b\u0002\u0010\u0014\u001a\u00020\u00192\b\b\u0002\u0010\u0015\u001a\u00020\u00192\b\b\u0002\u0010\u0016\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001d¨\u0006\u001f"}, d2 = {"Lt2/o4;", "insets", "j", "(Lt2/o4;Lt2/o4;)Lt2/o4;", "h", "Lt2/y4;", "sides", "i", "(Lt2/o4;I)Lt2/o4;", "Lt2/h3;", "g", "(Lt2/o4;Lz3/q;I)Lt2/h3;", "Ll6/e;", "density", "f", "(Lt2/o4;Ll6/e;)Lt2/h3;", "a", "()Lt2/o4;", "", "left", "top", "right", "bottom", "b", "(IIII)Lt2/o4;", "Ll6/i;", "d", "(FFFF)Lt2/o4;", "Lt2/u0;", "Lt2/u0;", "EmptyWindowInsets", "foundation-layout"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Insets f70775a = new Insets(0, 0, 0, 0);

    public static final o4 a() {
        return f70775a;
    }

    public static final o4 b(int i11, int i12, int i13, int i14) {
        return new Insets(i11, i12, i13, i14);
    }

    public static /* synthetic */ o4 c(int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = 0;
        }
        if ((i15 & 2) != 0) {
            i12 = 0;
        }
        if ((i15 & 4) != 0) {
            i13 = 0;
        }
        if ((i15 & 8) != 0) {
            i14 = 0;
        }
        return b(i11, i12, i13, i14);
    }

    public static final o4 d(float f11, float f12, float f13, float f14) {
        return new Insets(f11, f12, f13, f14, null);
    }

    public static /* synthetic */ o4 e(float f11, float f12, float f13, float f14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = l6.i.j(0);
        }
        if ((i11 & 2) != 0) {
            f12 = l6.i.j(0);
        }
        if ((i11 & 4) != 0) {
            f13 = l6.i.j(0);
        }
        if ((i11 & 8) != 0) {
            f14 = l6.i.j(0);
        }
        return d(f11, f12, f13, f14);
    }

    public static final h3 f(o4 o4Var, l6.e eVar) {
        return new InsetsPaddingValues(o4Var, eVar);
    }

    public static final h3 g(o4 o4Var, InterfaceC3901q interfaceC3901q, int i11) {
        if (C3804c0.m()) {
            C3804c0.q(-1485016250, i11, -1, "androidx.compose.foundation.layout.asPaddingValues (WindowInsets.kt:221)");
        }
        InsetsPaddingValues a2Var = new InsetsPaddingValues(o4Var, (l6.e) interfaceC3901q.Q(androidx.compose.ui.platform.c1.h()));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return a2Var;
    }

    public static final o4 h(o4 o4Var, o4 o4Var2) {
        return new p0(o4Var, o4Var2);
    }

    public static final o4 i(o4 o4Var, int i11) {
        return new o2(o4Var, i11, null);
    }

    public static final o4 j(o4 o4Var, o4 o4Var2) {
        return new f4(o4Var, o4Var2);
    }
}
