package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.i;

/* JADX INFO: renamed from: p3.e2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FloatingActionButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lp3/e2;", "", "<init>", "()V", "Ll6/i;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "Lp3/f2;", "a", "(FFFFLz3/q;II)Lp3/f2;", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2659e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2659e2 f60265a = new C2659e2();

    private C2659e2() {
    }

    public final InterfaceC2666f2 a(float f11, float f12, float f13, float f14, InterfaceC3901q interfaceC3901q, int i11, int i12) {
        if ((i12 & 1) != 0) {
            f11 = i.j(6);
        }
        float f15 = f11;
        if ((i12 & 2) != 0) {
            f12 = i.j(12);
        }
        float f16 = f12;
        if ((i12 & 4) != 0) {
            f13 = i.j(8);
        }
        float f17 = f13;
        if ((i12 & 8) != 0) {
            f14 = i.j(8);
        }
        float f18 = f14;
        if (C3804c0.m()) {
            C3804c0.q(380403812, i11, -1, "androidx.compose.material.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:238)");
        }
        boolean z11 = ((((i11 & 14) ^ 6) > 4 && interfaceC3901q.c(f15)) || (i11 & 6) == 4) | ((((i11 & R.styleable.AppCompatTheme_toolbarNavigationButtonStyle) ^ 48) > 32 && interfaceC3901q.c(f16)) || (i11 & 48) == 32) | ((((i11 & 896) ^ 384) > 256 && interfaceC3901q.c(f17)) || (i11 & 384) == 256) | ((((i11 & 7168) ^ 3072) > 2048 && interfaceC3901q.c(f18)) || (i11 & 3072) == 2048);
        Object objE = interfaceC3901q.E();
        if (z11 || objE == InterfaceC3901q.INSTANCE.a()) {
            C2727o0 c2727o0 = new C2727o0(f15, f16, f17, f18, null);
            interfaceC3901q.w(c2727o0);
            objE = c2727o0;
        }
        C2727o0 c2727o02 = (C2727o0) objE;
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return c2727o02;
    }
}
