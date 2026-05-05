package kotlin;

import com.adyen.threeds2.R;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import l6.i;
import v4.t1;

/* JADX INFO: renamed from: p3.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ElevationOverlay.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lp3/n0;", "Lp3/w1;", "<init>", "()V", "Lv4/r1;", "color", "Ll6/i;", "elevation", "a", "(JFLz3/q;I)J", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class C2720n0 implements InterfaceC2779w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2720n0 f60588a = new C2720n0();

    private C2720n0() {
    }

    @Override // kotlin.InterfaceC2779w1
    public long a(long j11, float f11, InterfaceC3901q interfaceC3901q, int i11) {
        interfaceC3901q.Y(-1687113661);
        if (C3804c0.m()) {
            C3804c0.q(-1687113661, i11, -1, "androidx.compose.material.DefaultElevationOverlay.apply (ElevationOverlay.kt:67)");
        }
        Colors colorsA = C2762t2.f60738a.a(interfaceC3901q, 6);
        if (i.i(f11, i.j(0)) <= 0 || colorsA.m()) {
            interfaceC3901q.Y(-1095489470);
            interfaceC3901q.R();
        } else {
            interfaceC3901q.Y(-1095627978);
            j11 = t1.g(C2797z1.f(j11, f11, interfaceC3901q, i11 & R.styleable.AppCompatTheme_windowNoTitle), j11);
            interfaceC3901q.R();
        }
        if (C3804c0.m()) {
            C3804c0.p();
        }
        interfaceC3901q.R();
        return j11;
    }
}
