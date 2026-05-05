package kotlin;

import com.adyen.threeds2.R;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import k5.a;
import kotlin.Metadata;
import u4.e;
import u4.g;

/* JADX INFO: renamed from: l5.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutCoordinates.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0005J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\u0005J\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0012\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u0010H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0016\u0010%\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0016\u0010'\u001a\u0004\u0018\u00010\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0014\u0010*\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006+À\u0006\u0003"}, d2 = {"Ll5/a0;", "", "Lu4/e;", "relativeToScreen", "h", "(J)J", "relativeToLocal", "o", "relativeToWindow", "G", "Y", "u0", "sourceCoordinates", "relativeToSource", "Z", "(Ll5/a0;J)J", "", "includeMotionFrameOfReference", "v", "(Ll5/a0;JZ)J", "clipBounds", "Lu4/g;", "T", "(Ll5/a0;Z)Lu4/g;", "Lv4/k3;", "matrix", "Ll30/j0;", i.f21753n, "(Ll5/a0;[F)V", "h0", "([F)V", "Ll6/s;", "b", "()J", "size", "s0", "()Ll5/a0;", "parentLayoutCoordinates", "C", "parentCoordinates", "d", "()Z", "isAttached", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2371a0 {
    static /* synthetic */ long Q(InterfaceC2371a0 interfaceC2371a0, InterfaceC2371a0 interfaceC2371a02, long j11, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localPositionOf-S_NoaFU");
        }
        if ((i11 & 2) != 0) {
            j11 = e.INSTANCE.c();
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        return interfaceC2371a0.v(interfaceC2371a02, j11, z11);
    }

    static /* synthetic */ g U(InterfaceC2371a0 interfaceC2371a0, InterfaceC2371a0 interfaceC2371a02, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localBoundingBoxOf");
        }
        if ((i11 & 2) != 0) {
            z11 = true;
        }
        return interfaceC2371a0.T(interfaceC2371a02, z11);
    }

    InterfaceC2371a0 C();

    long G(long relativeToWindow);

    default void H(InterfaceC2371a0 sourceCoordinates, float[] matrix) {
        a.f("transformFrom is not implemented on this LayoutCoordinates");
    }

    g T(InterfaceC2371a0 sourceCoordinates, boolean clipBounds);

    long Y(long relativeToLocal);

    long Z(InterfaceC2371a0 sourceCoordinates, long relativeToSource);

    long b();

    boolean d();

    default long h(long relativeToScreen) {
        return e.INSTANCE.b();
    }

    default void h0(float[] matrix) {
        throw new UnsupportedOperationException("transformToScreen is not implemented on this LayoutCoordinates");
    }

    default long o(long relativeToLocal) {
        return e.INSTANCE.b();
    }

    InterfaceC2371a0 s0();

    long u0(long relativeToLocal);

    default long v(InterfaceC2371a0 sourceCoordinates, long relativeToSource, boolean includeMotionFrameOfReference) {
        throw new UnsupportedOperationException("localPositionOf is not implemented on this LayoutCoordinates");
    }
}
