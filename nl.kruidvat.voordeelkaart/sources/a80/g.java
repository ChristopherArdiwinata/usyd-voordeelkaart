package a80;

import com.adyen.threeds2.R;
import i2.a0;
import i2.c0;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: ZoomState.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "maxScale", "Lu4/k;", "contentSize", "Li2/a0;", "velocityDecay", "initialScale", "La80/f;", "a", "(FJLi2/a0;FLz3/q;II)La80/f;", "zoomable"}, k = 2, mv = {2, 3, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {
    public static final f a(float f11, long j11, a0<Float> a0Var, float f12, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            f11 = 5.0f;
        }
        float f13 = f11;
        if ((i12 & 2) != 0) {
            j11 = u4.k.INSTANCE.b();
        }
        long j12 = j11;
        if ((i12 & 4) != 0) {
            a0Var = c0.c(0.0f, 0.0f, 3, null);
        }
        a0<Float> a0Var2 = a0Var;
        if ((i12 & 8) != 0) {
            f12 = 1.0f;
        }
        float f14 = f12;
        if (C3804c0.m()) {
            C3804c0.q(-1217676006, i11, -1, "net.engawapg.lib.zoomable.rememberZoomState (ZoomState.kt:422)");
        }
        boolean z11 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.c(f13)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.e(j12)) || (i11 & 48) == 32) | ((((i11 & 7168) ^ 3072) > 2048 && interfaceC3901q.c(f14)) || (i11 & 3072) == 2048);
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            f fVar = new f(f13, j12, a0Var2, f14, null);
            interfaceC3901q.w(fVar);
            objE = fVar;
        }
        f fVar2 = (f) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return fVar2;
    }
}
